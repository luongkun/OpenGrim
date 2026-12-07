package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/o1
public class o1 extends Record {

    private W5 ol; // La/W5;
    private Map OJ; // Ljava/util/Map;
    private Map Oe; // Ljava/util/Map;
    private static int[][] p; // [[I
    private static int D; // I
    private static int d; // I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public o1(W5 arg0, Map arg1, Map arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d7745f0  ((Ljava/util/Set;)Ljava/util/List;)
    // lift confidence: low
    public static List j(Set arg0) {
            long v8;
            long v11;
            long v22;
            long v24;
            long v31;
            long v41;
            long v47;
            long v49;
            long v55;
            long v57;
            long v62;
            long v63;
            long v67;
            long v75;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v102;
            long v107;
            long v112;
            long v118;
            long v123;
            int v127;
            long v134;
            int v142;
            long v156;
            long v158;
            long v162;
            long v163;
            long v164;
            long v170;
            long v183;
            long v184;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = o1.a ^ 0x5DFA2A6EAABE;
        if (LinkedHashMap.class == 0) {
            // goto LABEL_4;
        }
        v11 = new LinkedHashMap();
        if (v11 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v11 == 0) {
            // goto LABEL_170;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 != 0) {
            v163 = arg0.iterator();
            while (1) {
                if (self.hasNext == 0) {
                    break;
                }
                if (v163 == 0) {
                    // goto LABEL_170;
                }
                v163 = (int)(v163.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v163) == 0) {
                    v134 = new ArrayList();
                    if (v134 != 0) {
                        if (v11 == 0) {
                            // goto LABEL_170;
                        }
                        if (v134 == 0) {
                            // goto LABEL_170;
                        }
                        super.<init>(v11.size());
                        if (v11 == 0) {
                            // goto LABEL_170;
                        }
                        v163 = v11.values();
                        if (v163 == 0) {
                            // goto LABEL_170;
                        }
                        v163 = v163.iterator();
                        while (1) {
                            if (self.hasNext == 0) {
                                break;
                            }
                            if (v163 == 0) {
                                // goto LABEL_170;
                            }
                            v163 = (int)(v163.hasNext());
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (((int)v163) == 0) {
                                if (0 != 0) {
                                    PopLocalFrame(v134);
                                }
                                return null;
                            }
                            if (self.next == 0) {
                                // goto LABEL_4;
                            }
                            if (v163 == 0) {
                                // goto LABEL_170;
                            }
                            v163 = v163.next();
                            if ((v163 instanceof List) == 0) {
                                // goto LABEL_173;
                            }
                            v164 = o1.O(v163);
                            if (v134 == 0) {
                                // goto LABEL_170;
                            }
                            v163 = v134.add(v164);
                            if (0 >= 0xFF) {
                            } else {
                                ++v142;
                            }
                            continue;
                            // goto LABEL_4;
                        }
                    }
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                if (v163 == 0) {
                    // goto LABEL_170;
                }
                v163 = v163.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (wX.class == 0) {
                    break;
                }
                if ((v163 instanceof wX) == 0) {
                    // goto LABEL_173;
                }
                if (((int)(NativeSupport.raw(26268, v162))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v22 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v24 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v24[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v24[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v24[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v31 = MethodType.methodType();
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
                    v22.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v41 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v41[0] = Object.class;
                    v41[1] = Long.TYPE;
                    v41[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v47 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v49 = new Object[3];
                    v49[0] = v22;
                    v49[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v49[2] = v47;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v162 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v162 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v55 = NewGlobalRef(v162);
                    v162 = sub_46EF4360ED20(env, 26268, v55);
                }
                if (Object.class == 0) {
                    break;
                }
                v57 = new Object[3];
                v57[0] = v163;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v62 = Long.valueOf();
                v57[1] = v62;
                if (NativeSupport.hasException()) {
                    break;
                }
                v63 = Long.valueOf();
                v57[2] = v63;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v67 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Long.class == 0) {
                    break;
                }
                if (self.longValue == 0) {
                    break;
                }
                v164 = v67.longValue();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v164 = Long.valueOf(v164);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(26269, v162))) == 0) {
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
                    if (Object.class == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v75 = new Class[1];
                    v75[0] = Object.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v184 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (o1.class == 0) {
                        break;
                    }
                    if (MethodHandleNatives.class == 0) {
                        break;
                    }
                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v86 = new Class[1];
                    v86[0] = Long.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v156 = (int)(((int)(v86 >>> 32)) >>> 32);
                    v88 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v156 = 6;
                    v183 = MethodHandleNatives.linkMethodHandleConstant();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v90 = new Class[1];
                    v90[0] = Long.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v92 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v94 = new Class[6];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v94[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v94[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v94[2] = MethodType.class;
                    v94[3] = MethodType.class;
                    if (MethodHandle.class == 0) {
                        break;
                    }
                    v94[4] = MethodHandle.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v94[5] = MethodType.class;
                    v102 = MethodType.methodType();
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
                    v170 = v170.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v158 = new Class[0];
                    v107 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v112 = new Object[6];
                    v112[0] = v170;
                    v112[1] = "apply";
                    v112[2] = v107;
                    v112[3] = v184;
                    v112[4] = v183;
                    v112[5] = v92;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v162 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v162 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v118 = NewGlobalRef(v162);
                    v162 = sub_46EF4360ED20(env, 26269, v118);
                }
                if (Object.class == 0) {
                    break;
                }
                new Object[0];
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v123 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Map.class == 0) {
                    break;
                }
                if (self.computeIfAbsent == 0) {
                    break;
                }
                if (v11 == 0) {
                    // goto LABEL_170;
                }
                v163 = v11.computeIfAbsent(v164);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (List.class == 0) {
                    break;
                }
                if ((v163 instanceof List) == 0) {
                    // label LABEL_173:
                    // goto LABEL_171;
                }
                if (v163 == 0) {
                    // goto LABEL_170;
                }
                v163 = v163.add(v163);
                if (0 >= 0xFF) {
                } else {
                    v127 = 0 + 1;
                }
                continue;
                break;
            }
        } else {
            // label LABEL_170:
            // label LABEL_171:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d776820  ((Ljava/util/List;Ljava/util/Set;)La/o1;)
    // lift confidence: low
    private static o1 O(List arg0, Set arg1) {
            long v10;
            long v13;
            long v17;
            long v24;
            long v27;
            long v33;
            long v34;
            long v35;
            long v39;
            int v44;
            long v50;
            int v57;
            long v66;
            long v69;
            long v74;
            long v87;
            long v89;
            long v95;
            long v100;
            long v111;
            long v112;
            long v113;
            long v117;
            long v118;
            long v119;
            long v122;
            long v123;
            long v124;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = o1.a ^ 0x4D448A6957DF;
        if (HashSet.class == 0) {
            // goto LABEL_4;
        }
        v13 = new HashSet();
        if (v13 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v13 == 0) {
            // goto LABEL_94;
        }
        super.<init>(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (EnumMap.class == 0) {
            // goto LABEL_4;
        }
        v17 = new EnumMap();
        if (v17 == 0) {
            // goto LABEL_4;
        }
        if (CU.class == 0) {
            // goto LABEL_4;
        }
        if (EnumMap.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v17 == 0) {
            // goto LABEL_94;
        }
        super.<init>(CU.class);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v24 = new EnumMap();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        if (CU.class == 0) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_94;
        }
        super.<init>(CU.class);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(26272, v122))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v117 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (o1.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v118 = v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v123 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v123[0] = Long.TYPE;
            v123[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v89 = new Object[3];
            v89[0] = v117;
            v89[1] = "\u00ec";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v122 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v122 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v95 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(a1, 26272, v95);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v33 = Long.valueOf();
        v34 = env;
        NativeSupport.raw(a1, v27, 0, v33);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v35 = Long.valueOf();
        v27[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v39 == 0) {
            // goto LABEL_94;
        }
        v111 = 0;
        v112 = v39.length;
        v118 = v39.length;
        if (v39.length > 0) {
            v124 = v118;
            while (1) {
                v119 = 0;
                v123 = 0;
                v112 = 0;
                if (v39 == 0) {
                    // goto LABEL_94;
                }
                if ((((int)v112) >= v39.length) || (((int)v112) < 0)) {
                    // goto LABEL_95;
                }
                v50 = v39[v112];
                if (o1.class == 0) {
                    // goto LABEL_4;
                }
                if (o1.v == 0) {
                    // goto LABEL_4;
                }
                v113 = o1.v(arg0);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Map.class == 0) {
                    // goto LABEL_4;
                }
                if (self.put == 0) {
                    // goto LABEL_4;
                }
                if (v17 == 0) {
                    // goto LABEL_94;
                }
                v111 = v17.put(v50);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (o1.v == 0) {
                    // goto LABEL_4;
                }
                v113 = o1.v(arg0);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Map.class == 0) {
                    // goto LABEL_4;
                }
                if (self.put == 0) {
                    // goto LABEL_4;
                }
                if (v24 == 0) {
                    // goto LABEL_94;
                }
                v111 = v24.put(v50);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v119) >= 0xFF) {
                } else {
                    v57 = v119 + 1;
                }
                v111 = v123 + 1;
                v44 = v123 + 1;
                v112 = v124;
                if (((int)v118) == (((int)v123) + 1)) {
                    // goto LABEL_85;
                }
            }
        }
        // label LABEL_85:
        if (o1.class == 0) {
            // goto LABEL_4;
        }
        v100 = new o1();
        if (v100 == 0) {
            // goto LABEL_4;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v100 == 0) {
            // label LABEL_94:
            // label LABEL_95:
            // goto LABEL_4;
        }
        super.method(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            PopLocalFrame(v100);
        }
    }

    // native EA: 0x46ef3d777a30  ((Ljava/util/List;)La/W5;)
    // lift confidence: low
    private static W5 g(List arg0) {
            long v8;
            long v10;
            byte v13;
            long v27;
            long v30;
            long v32;
            long v39;
            long v44;
            long v54;
            long v56;
            long v62;
            long v64;
            long v69;
            long v70;
            long v74;
            int v75;
            long v87;
            long v88;
            long v90;
            long v100;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = o1.a ^ 0x5DE1FEFEE937;
        if (W5.class == 0) {
            // goto LABEL_4;
        }
        v10 = new W5();
        if (v10 == 0) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.getFirst == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_81;
        }
        v90 = arg0.getFirst();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wX.class == 0) {
            // goto LABEL_4;
        }
        v13 = v90 instanceof wX;
        if (v13 == 0) {
            // label LABEL_85:
            // goto LABEL_82;
        }
        if (W5.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v10 == 0) {
            // goto LABEL_81;
        }
        super.<init>(v90);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_81:
            // label LABEL_82:
            // goto LABEL_4;
        }
        v88 = arg0.iterator();
        while (1) {
            if (self.hasNext == 0) {
                break;
            }
            if (v88 == 0) {
                // goto LABEL_81;
            }
            v88 = (int)(v88.hasNext());
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v88) == 0) {
                if (0 != 0) {
                    PopLocalFrame(v10);
                }
                return null;
            }
            if (self.next == 0) {
                break;
            }
            if (v88 == 0) {
                // goto LABEL_81;
            }
            v88 = v88.next();
            if (NativeSupport.hasException()) {
                break;
            }
            if (wX.class == 0) {
                break;
            }
            if ((v88 instanceof wX) == 0) {
                // goto LABEL_85;
            }
            v27 = new W5();
            if (v27 != 0) {
                if (v27 == 0) {
                    // goto LABEL_81;
                }
                super.<init>(v88);
                if (((int)(NativeSupport.raw(26274, v87))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v30 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v32 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v32[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v32[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v32[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v39 = MethodType.methodType();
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
                    v100 = v30.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v44 = new Class[4];
                    if (Object.class == 0) {
                        break;
                    }
                    v44[0] = Object.class;
                    v44[1] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v44[2] = Long.TYPE;
                    v44[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v54 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v56 = new Object[3];
                    v56[0] = v30;
                    v56[1] = "o";
                    v56[2] = v54;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v87 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v87 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v62 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 26274, v62);
                }
                v64 = new Object[4];
                v64[0] = v10;
                v64[1] = v27;
                v69 = Long.valueOf();
                v64[2] = v69;
                v70 = Long.valueOf();
                v64[3] = v70;
                v74 = InternalUtil.invokeSpread();
                if (0 >= 0xFF) {
                } else {
                    v75 = 0 + 1;
                }
                continue;
            }
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d7789e0  ((Ljava/util/List;Ljava/util/Set;Ljava/util/Set;La/CU;)Ljava/util/List;)
    // lift confidence: low
    private static List v(List arg0, Set arg1, Set arg2, CU arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v44;
            long v47;
            long v52;
            int v83;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v114;
            long v116;
            long v122;
            long v124;
            long v128;
            long v133;
            long v134;
            long v138;
            int v139;
            long v140;
            long v142;
            long v144;
            long v151;
            long v155;
            long v169;
            long v171;
            long v177;
            long v179;
            long v183;
            long v188;
            long v189;
            long v193;
            int v200;
            int v212;
            long v218;
            long v220;
            long v223;
            long v229;
            long v232;
            long v238;
            long v241;
            long v243;
            long v249;
            long v255;
            long v257;
            long v260;
            long v265;
            long v271;
            long v277;
            long v280;
            long v282;
            long v288;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v308;
            long v313;
            long v315;
            long v316;
            long v317;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v12 = o1.a ^ 0x1BD89248FD80;
        if (((int)(NativeSupport.raw(26276, v298))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v218 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v220 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v223 = env;
            NativeSupport.raw(a1, v220, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v220[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v220[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v297 = v218.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v232 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v238 = GetStaticObjectField(Long.class);
            v232[0] = v238;
            v232[1] = Long.TYPE;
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
            v243[0] = v218;
            v243[1] = "\u00ec";
            v243[2] = v241;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v249 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 26276, v249);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (arg3 == 0) {
            // goto LABEL_216;
        }
        v301 = arg3.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v302 = 3;
        v301 = (((-3) * ((((int)v301) + 1) / 3)) + v301) + 1;
        if (v24 == 0) {
            // goto LABEL_216;
        }
        if ((((int)v301) >= v24.length) || (((int)v301) < 0)) {
            // goto LABEL_219;
        }
        v28 = v24[v301];
        if (((int)(NativeSupport.raw(26277, v298))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v255 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v257 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v260 = env;
            NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v257[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v257[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v265 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (o1.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v299 = v255.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v271 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v277 = GetStaticObjectField(Long.class);
            v271[0] = v277;
            v271[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v280 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v282 = new Object[3];
            v282[0] = v255;
            v282[1] = "\u00ec";
            v282[2] = v280;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v288 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 26277, v288);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        v301 = arg3.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v302 = 3;
        v301 = (((-3) * ((((int)v301) + 2) / 3)) + v301) + 2;
        if (v40 != 0) {
            if ((((int)v301) < v40.length) && (((int)v301) >= 0)) {
                v44 = v40[v301];
                if (HashSet.class == 0) {
                    // goto LABEL_4;
                }
                v47 = new HashSet();
                if (v47 == 0) {
                    // goto LABEL_4;
                }
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v47 != 0) {
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (ArrayList.class == 0) {
                        // goto LABEL_4;
                    }
                    v52 = new ArrayList();
                    if (v52 == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v52 != 0) {
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (List.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.iterator == 0) {
                            // goto LABEL_4;
                        }
                        v300 = arg0.iterator();
                        while (1) {
                            v308 = 0;
                            if (self.hasNext == 0) {
                                break;
                            }
                            if (v300 == 0) {
                                // goto LABEL_216;
                            }
                            v300 = (int)(v300.hasNext());
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (((int)v300) == 0) {
                                if (o1.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (o1.T == 0) {
                                    // goto LABEL_4;
                                }
                                v300 = o1.T(v52);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (0 != 0) {
                                    PopLocalFrame(v300);
                                }
                                return null;
                            }
                            if (self.next == 0) {
                                // goto LABEL_4;
                            }
                            if (v300 == 0) {
                                // goto LABEL_216;
                            }
                            v300 = v300.next();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (wX.class == 0) {
                                // goto LABEL_4;
                            }
                            if ((v300 instanceof wX) == 0) {
                                // goto LABEL_217;
                            }
                            if (o1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (o1.p == 0) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (o1.p == 0) {
                                // goto LABEL_216;
                            }
                            v300 = 0;
                            v301 = o1.p.length;
                            if (o1.p.length > 0) {
                                while (1) {
                                    v313 = v308;
                                    v316 = 0;
                                    v301 = 0;
                                    if (o1.p == 0) {
                                        // goto LABEL_216;
                                    }
                                    if ((((int)v301) >= o1.p.length) || (((int)v301) < 0)) {
                                        // goto LABEL_219;
                                    }
                                    v303 = 0;
                                    if (o1.p[0] == 0) {
                                        // goto LABEL_216;
                                    }
                                    v83 = o1.p[0].length;
                                    if ((((int)v303) >= v83) || ((v303 & 0x80000000) != 0)) {
                                        // goto LABEL_219;
                                    }
                                    v84 = GetPrimitiveArrayCritical(o1.p[0], 0);
                                    v302 = *(v84 + (4 * ((int)v303)));
                                    ReleasePrimitiveArrayCritical(o1.p[0], v84, 2);
                                    v302 = -((int)v302);
                                    if (((int)(NativeSupport.raw(26279, v298))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v86 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v88 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v88[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v88[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v88[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v95 = MethodType.methodType();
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
                                        v317 = v86.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v100 = new Class[5];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v100[0] = Object.class;
                                        v100[1] = Object.class;
                                        if (Integer.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v100[2] = Integer.TYPE;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v100[3] = Long.TYPE;
                                        v100[4] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v114 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v116 = new Object[3];
                                        v116[0] = v86;
                                        v116[1] = "o";
                                        v116[2] = v114;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v298 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v298 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v122 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(a1, 26279, v122);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v124 = new Object[5];
                                    v124[0] = v300;
                                    v124[1] = v28;
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v128 = Integer.valueOf();
                                    v124[2] = v128;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v133 = Long.valueOf();
                                    v124[3] = v133;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v134 = Long.valueOf();
                                    v124[4] = v134;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v138 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v303 = 1;
                                    v139 = o1.p[0].length;
                                    if ((((int)v303) >= v139) || ((v303 & 0x80000000) != 0)) {
                                        // goto LABEL_219;
                                    }
                                    v140 = GetPrimitiveArrayCritical(o1.p[0], 0);
                                    v302 = *(v140 + (4 * ((int)v303)));
                                    ReleasePrimitiveArrayCritical(o1.p[0], v140, 2, v124);
                                    v302 = -((int)v302);
                                    if (((int)(NativeSupport.raw(26281, v298))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v142 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v144 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v144[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v144[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v144[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v151 = MethodType.methodType();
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
                                        v317 = v142.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v155 = new Class[5];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v155[0] = Object.class;
                                        v155[1] = Object.class;
                                        if (Integer.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v155[2] = Integer.TYPE;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v155[3] = Long.TYPE;
                                        v155[4] = Long.TYPE;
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
                                        v171[0] = v142;
                                        v171[1] = "o";
                                        v171[2] = v169;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v298 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v298 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v177 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(a1, 26281, v177);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v179 = new Object[5];
                                    v179[0] = v138;
                                    v179[1] = v44;
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v183 = Integer.valueOf();
                                    v179[2] = v183;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v188 = Long.valueOf();
                                    v179[3] = v188;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v189 = Long.valueOf();
                                    v179[4] = v189;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v193 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Set.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.add == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v47 == 0) {
                                        // goto LABEL_216;
                                    }
                                    v300 = v47.add(v193);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)v300) != 0) {
                                        if (o1.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (o1.d == 0) {
                                            // goto LABEL_4;
                                        }
                                        v300 = o1.d(v193);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v300) != 0) {
                                            if (List.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.add == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v52 == 0) {
                                                // goto LABEL_216;
                                            }
                                            v300 = v52.add(v193);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        }
                                    }
                                    if (((int)v313) >= 0xFF) {
                                    } else {
                                        v200 = v313 + 1;
                                    }
                                    v315 = v316 + 1;
                                    v300 = v316 + 1;
                                    v301 = o1.p.length;
                                    v308 = v200;
                                    if (o1.p.length == ((int)v315)) {
                                        // goto LABEL_185;
                                    }
                                }
                            }
                            // label LABEL_185:
                            if (((int)(v308 + 1)) >= 0x100) {
                            } else {
                                v212 = v308 + 1;
                            }
                            if (Iterator.class == 0) {
                                // goto LABEL_4;
                            }
                        }
                        // goto LABEL_4;
                    }
                }
                // goto LABEL_216;
            }
            // label LABEL_219:
            // label LABEL_217:
            // goto LABEL_4;
        }
        // label LABEL_216:
        // goto LABEL_217;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d77bf90  ((La/wX;Ljava/util/Set;Ljava/util/Set;La/CU;La/CU;)Z)
    // lift confidence: low
    private static boolean d(wX arg0, Set arg1, Set arg2, CU arg3, CU arg4) {
            int v25;
            int v30;
            long v31;
            long v33;
            long v35;
            long v42;
            long v46;
            long v60;
            long v62;
            long v68;
            long v70;
            long v74;
            long v79;
            long v80;
            long v84;
            int v90;
            long v91;
            long v93;
            long v95;
            long v102;
            long v106;
            long v120;
            long v122;
            long v128;
            long v130;
            long v134;
            long v139;
            long v140;
            long v144;
            int v147;
            int v150;
            int v161;
            long v169;
            long v177;
            long v179;
            long v180;
            long v181;
            long v182;
            long v186;
            long v187;
            long v201;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (p == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.p == 0) {
                // goto LABEL_143;
            }
            v25 = jni_558(env);
            if (((int)o1.a) >= v25) {
                break;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v182 = 0;
            if (Object.p == 0) {
                // goto LABEL_143;
            }
            if ((((int)v182) < Object.p.length) && ((v182 & 0x80000000) == 0)) {
                v182 = 0;
                if (Object.p[0] == 0) {
                    // goto LABEL_143;
                }
                v30 = Object.p[0].length;
                if ((((int)v182) < v30) && ((v182 & 0x80000000) == 0)) {
                    v31 = GetPrimitiveArrayCritical(Object.p[0], 0);
                    v181 = *(v31 + (4 * ((int)v182)));
                    ReleasePrimitiveArrayCritical(Object.p[0], v31, 2);
                    if (((int)(NativeSupport.raw(26283, v177))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v33 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v35 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v35[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v35[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v35[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v42 = MethodType.methodType();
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
                        v201 = v33.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v46 = new Class[5];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v46[0] = Object.class;
                        v46[1] = Object.class;
                        if (Integer.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v46[2] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v46[3] = Long.TYPE;
                        v46[4] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v60 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v62 = new Object[3];
                        v62[0] = v33;
                        v62[1] = "o";
                        v62[2] = v60;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v177 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v177 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v68 = NewGlobalRef(v177);
                        v177 = sub_46EF4360ED20(env, 26283, v68);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v70 = new Object[5];
                    v70[0] = arg0;
                    v70[1] = arg3;
                    if (Integer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v74 = Integer.valueOf();
                    v70[2] = v74;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v79 = Long.valueOf();
                    v70[3] = v79;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v80 = Long.valueOf();
                    v70[4] = v80;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v84 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (o1.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v182 = 0;
                    if (Object.p == 0) {
                        // goto LABEL_143;
                    }
                    if ((((int)v182) < Object.p.length) && ((v182 & 0x80000000) == 0)) {
                        v182 = 1;
                        if (Object.p[0] == 0) {
                            // goto LABEL_143;
                        }
                        v90 = Object.p[0].length;
                        if ((((int)v182) < v90) && ((v182 & 0x80000000) == 0)) {
                            v91 = GetPrimitiveArrayCritical(Object.p[0], 0);
                            v181 = *(v91 + (4 * ((int)v182)));
                            ReleasePrimitiveArrayCritical(Object.p[0], v91, 2, v70);
                            if (((int)(NativeSupport.raw(26284, v177))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v93 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v95 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v95[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v95[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v95[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v102 = MethodType.methodType();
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
                                v93.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v106 = new Class[5];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v106[0] = Object.class;
                                v106[1] = Object.class;
                                if (Integer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v106[2] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v106[3] = Long.TYPE;
                                v106[4] = Long.TYPE;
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
                                v122[0] = v93;
                                v122[1] = "o";
                                v122[2] = v120;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v177 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v177 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v128 = NewGlobalRef(v177);
                                v177 = sub_46EF4360ED20(env, 26284, v128);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v130 = new Object[5];
                            v130[0] = v84;
                            v130[1] = arg4;
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v134 = Integer.valueOf();
                            v130[2] = v134;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v139 = Long.valueOf();
                            v130[3] = v139;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v140 = Long.valueOf();
                            v130[4] = v140;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v144 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Set.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.contains == 0) {
                                // goto LABEL_4;
                            }
                            if (arg2 == 0) {
                                // goto LABEL_143;
                            }
                            v179 = arg2.contains(v144);
                            if (((int)v179) != 0) {
                                v181 = 0;
                                v147 = 0 | (1 << 0);
                                if (0 == 0) {
                                }
                                v180 = 1 << 0;
        }
                            v186 = 0;
                            if (0 >= 0xFF) {
                            } else {
                                v150 = 0 + 1;
                            }
                            v187 = v150;
                            v161 = 0 + 1;
                            v179 = 0 + 1;
                            continue;
                            // goto LABEL_4;
                        }
                    }
                }
            }
            // goto LABEL_144;
        }
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.contains == 0) {
            // goto LABEL_4;
        }
        if (v186 == 0) {
            // label LABEL_143:
            // label LABEL_144:
            // goto LABEL_4;
        }
        v179 = v186.contains(&0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v179) != 0) {
            v179 = 0;
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.bitCount == 0) {
                // goto LABEL_4;
            }
            v179 = Integer.bitCount(v179);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v180 = 1;
            if ((((int)v179) == 1) || (v180 = 3, ((int)v179) == 3)) {
            } else {
                v180 = 9;
                if (0 != 9) {
                    v180 = 6;
                    v169 = 0 == 6;
                }
            }
            v179 = v169;
            if (0 != 0) {
                PopLocalFrame(0);
            }
        } else {
            v179 = 0;
            if (0 != 0) {
                PopLocalFrame(0);
            }
        }
            return (PopLocalFrame(0) != 0);
    }

    // native EA: 0x46ef3d77dcc0  ((Ljava/util/List;La/CU;La/CU;La/CU;)Ljava/util/List;)
    // lift confidence: low
    private static List T(List arg0, CU arg1, CU arg2, CU arg3) {
            long v13;
            long v17;
            long v22;
            long v26;
            long v29;
            long v38;
            int v52;
            int v67;
            long v74;
            long v76;
            long v78;
            long v85;
            long v90;
            long v99;
            long v101;
            long v107;
            long v109;
            long v114;
            long v115;
            long v119;
            long v121;
            long v123;
            long v129;
            long v133;
            long v147;
            long v149;
            long v153;
            long v155;
            long v159;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v179;
            long v184;
            long v193;
            long v195;
            long v199;
            long v201;
            long v206;
            long v207;
            long v211;
            int v216;
            long v227;
            long v229;
            long v239;
            long v243;
            long v245;
            long v246;
            long v248;
            long v251;
            long v259;
            long v266;
            long v269;
            long v272;
            long v278;
            long v284;
            long v286;
            long v296;
            long v300;
            long v302;
            long v304;
            long v307;
            long v315;
            long v322;
            long v325;
            long v328;
            long v334;
            long v343;
            long v345;
            long v354;
            long v358;
            long v360;
            long v362;
            long v367;
            long v370;
            long v377;
            long v380;
            long v383;
            long v385;
            long v389;
            long v395;
            long v398;
            long v401;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v415;
            long v416;
            long v418;
            long v419;
            long v420;
            long v424;
            long v429;
            long v430;
            long v431;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v431 = o1.a ^ 0x761C0602241;
        if (((int)(NativeSupport.raw(26287, v409))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v412 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v227 = env;
            NativeSupport.raw(a1, Integer.class);
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v229 = new Class[1];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v229[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v413 = MethodType.methodType();
            if (NativeSupport.hasException()) {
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
            v239 = new Class[2];
            if (CU.class == 0) {
                // goto LABEL_4;
            }
            v239[0] = CU.class;
            if (wX.class == 0) {
                // goto LABEL_4;
            }
            v243 = env;
            NativeSupport.raw(a1, v239, 1);
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v395 = (int)(((int)(v239 >>> 32)) >>> 32);
            v245 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v395 = 6;
            v246 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v248 = new Class[1];
            v248[0] = wX.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v251 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v251[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v251[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v251[2] = MethodType.class;
            v251[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v251[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v251[5] = MethodType.class;
            v259 = MethodType.methodType();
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
            v412 = v412.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v266 = new Class[1];
            if (CU.class == 0) {
                // goto LABEL_4;
            }
            v266[0] = CU.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v272 = new Object[6];
            v272[0] = v412;
            v272[1] = "applyAsInt";
            v272[2] = v269;
            v272[3] = v413;
            v272[4] = v246;
            v272[5] = v410;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v409 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v409 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v278 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 26287, v278);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[1];
        v13[0] = arg2;
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v17 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Comparator.class == 0) {
            // goto LABEL_4;
        }
        if (Comparator.comparingInt == 0) {
            // goto LABEL_4;
        }
        v419 = Comparator.comparingInt(v17);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(26288, v409))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v412 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v284 = env;
            NativeSupport.raw(a1, Integer.class);
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v286 = new Class[1];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v286[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v413 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (o1.class == 0) {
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
            v296 = new Class[2];
            if (CU.class == 0) {
                // goto LABEL_4;
            }
            v296[0] = CU.class;
            if (wX.class == 0) {
                // goto LABEL_4;
            }
            v300 = env;
            NativeSupport.raw(a1, v296, 1);
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v398 = (int)(((int)(v296 >>> 32)) >>> 32);
            v302 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v398 = 6;
            v411 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v304 = new Class[1];
            v304[0] = wX.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v307 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v307[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v307[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v307[2] = MethodType.class;
            v307[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v307[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v307[5] = MethodType.class;
            v315 = MethodType.methodType();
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
            v412.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v322 = new Class[1];
            if (CU.class == 0) {
                // goto LABEL_4;
            }
            v322[0] = CU.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v328 = new Object[6];
            v328[0] = v412;
            v328[1] = "applyAsInt";
            v328[2] = v325;
            v328[3] = v413;
            v328[4] = v411;
            v328[5] = v410;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v409 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v409 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v334 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 26288, v334);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v22 = new Object[1];
        v22[0] = arg3;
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
        if (Comparator.class == 0) {
            // goto LABEL_4;
        }
        if (self.thenComparingInt == 0) {
            // goto LABEL_4;
        }
        if (v419 == 0) {
            // goto LABEL_305;
        }
        v419 = v419.thenComparingInt(v26);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(26290, v409))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v412 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v343 = env;
            v413 = NativeSupport.raw(a1, Integer.class);
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v345 = new Class[1];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v345[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v416 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (o1.class == 0) {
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
            v354 = new Class[2];
            if (CU.class == 0) {
                // goto LABEL_4;
            }
            v354[0] = CU.class;
            if (wX.class == 0) {
                // goto LABEL_4;
            }
            v358 = env;
            NativeSupport.raw(a1, v354, 1);
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v401 = (int)(((int)(v354 >>> 32)) >>> 32);
            v360 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v401 = 6;
            v415 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v362 = new Class[1];
            v362[0] = wX.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CallSite.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v367 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v370 = env;
            NativeSupport.raw(a1, v367, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v367[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v367[2] = MethodType.class;
            v367[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v367[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v367[5] = MethodType.class;
            v377 = MethodType.methodType();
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
            v411 = v412.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v380 = new Class[1];
            if (CU.class == 0) {
                // goto LABEL_4;
            }
            v380[0] = CU.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v383 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v385 = new Object[6];
            v385[0] = v412;
            v385[1] = "applyAsInt";
            v385[2] = v383;
            v385[3] = v416;
            v385[4] = v415;
            v385[5] = v410;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v409 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v409 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v389 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 26290, v389);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v29 = new Object[1];
        v29[0] = arg1;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v419 == 0) {
            // goto LABEL_305;
        }
        v419 = v419.method(arg1);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.sort == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_305;
        }
        arg0.sort(v419);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v38 = new ArrayList();
        if (v38 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v38 == 0) {
            // goto LABEL_305;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v418 = 0;
        if (List.class == 0) {
            // goto LABEL_4;
        }
        // label LABEL_47:
        v410 = 0;
        if (self.size == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_305:
            // label LABEL_306:
            // goto LABEL_4;
        }
        v419 = arg0.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v418) < ((int)v419)) {
            v419 = 0;
            if (self.get == 0) {
                // goto LABEL_4;
            }
            v418 = arg0.get(v419);
            if ((v418 instanceof wX) != 0) {
                v52 = 0 + 1;
                v418 = v52;
                while (1) {
                    v416 = v410;
                    v412 = v52;
                    if (self.size == 0) {
                        break;
                    }
                    if (arg0 == 0) {
                        // goto LABEL_305;
                    }
                    v419 = arg0.size();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (((int)v418) < ((int)v419)) {
                        v420 = 1;
                        v419 = v412;
                        if (self.get == 0) {
                            // goto LABEL_4;
                        }
                        if (arg0 == 0) {
                            // goto LABEL_305;
                        }
                        v418 = arg0.get(v419);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (wX.class == 0) {
                            // goto LABEL_4;
                        }
                        if ((v418 instanceof wX) == 0) {
                            // goto LABEL_353;
                        }
                        if (o1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (o1.Z == 0) {
                            // goto LABEL_4;
                        }
                        v418 = o1.Z(v418);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)v418) != 0) {
                            v419 = v412;
                            if (arg0 == 0) {
                                // goto LABEL_305;
                            }
                            v418 = arg0.get(v419);
                            if ((v418 instanceof wX) == 0) {
                                // goto LABEL_353;
                            }
                            if (((int)v416) >= 0xFF) {
                            } else {
                                v67 = v416 + 1;
                            }
                            v413 = v67;
                            v52 = v412 + 1;
                            v418 = v412 + 1;
                            continue;
                            // goto LABEL_4;
                        }
                    }
                    v74 = new W5();
                    if (v74 != 0) {
                        if (((int)(NativeSupport.raw(26292, v409))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v76 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v78 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v78[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v78[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v78[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v85 = MethodType.methodType();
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
                            v429 = v76.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v90 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v90[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v90[1] = Long.TYPE;
                            v90[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v99 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v101 = new Object[3];
                            v101[0] = v76;
                            v101[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                            v101[2] = v99;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v409 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v409 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v107 = NewGlobalRef(v409);
                            v409 = sub_46EF4360ED20(a1, 26292, v107);
                        }
                        v109 = new Object[3];
                        v109[0] = v418;
                        v114 = Long.valueOf();
                        v109[1] = v114;
                        v115 = Long.valueOf();
                        v109[2] = v115;
                        v119 = InternalUtil.invokeSpread();
                        v424 = 1;
                        if (((int)(NativeSupport.raw(26293, v409))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v121 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v123 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v123[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v123[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v123[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v129 = MethodType.methodType();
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
                            v430 = v121.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v133 = new Class[5];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v133[0] = Object.class;
                            v133[1] = Object.class;
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v133[2] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v133[3] = Long.TYPE;
                            v133[4] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v147 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v149 = new Object[3];
                            v149[0] = v121;
                            v149[1] = "o";
                            v149[2] = v147;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v409 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v409 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v153 = NewGlobalRef(v409);
                            v409 = sub_46EF4360ED20(a1, 26293, v153);
                        }
                        v155 = new Object[5];
                        v155[0] = v418;
                        v155[1] = v38;
                        v159 = Integer.valueOf();
                        v155[2] = v159;
                        v164 = Long.valueOf();
                        v155[3] = v164;
                        v165 = Long.valueOf();
                        v155[4] = v165;
                        v169 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(26294, v409))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v171 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v173 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v173[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v173[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v173[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v179 = MethodType.methodType();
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
                            v430 = v171.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v184 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v184[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v184[1] = Long.TYPE;
                            v184[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v193 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v195 = new Object[3];
                            v195[0] = v171;
                            v195[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                            v195[2] = v193;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v409 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v409 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v199 = NewGlobalRef(v409);
                            v409 = sub_46EF4360ED20(a1, 26294, v199);
                        }
                        v201 = new Object[3];
                        v201[0] = v169;
                        v206 = Long.valueOf();
                        v201[1] = v206;
                        v207 = Long.valueOf();
                        v201[2] = v207;
                        v211 = InternalUtil.invokeSpread();
                        if (v74 == 0) {
                            // goto LABEL_305;
                        }
                        super.<init>(v119);
                        if (v38 == 0) {
                            // goto LABEL_305;
                        }
                        v418 = v38.add(v74);
                        v216 = v416 + 1;
                        if (((int)(v416 + 1)) >= 0x100) {
        }
                        v418 = v412;
                        // goto LABEL_47;
                    }
                    // goto LABEL_4;
                }
                // goto LABEL_4;
            }
            // label LABEL_353:
            // goto LABEL_306;
            // goto LABEL_4;
            // goto LABEL_305;
        }
        if (0 != 0) {
            PopLocalFrame(v412);
        }
    }

    // native EA: 0x46ef3d782a90  ((La/wX;La/wX;La/CU;La/CU;La/CU;)Z)
    // lift confidence: medium
    private static boolean Z(wX arg0, wX arg1, CU arg2, CU arg3, CU arg4) {
            long v14;
            long v19;
            long v20;
            long v24;
            int v26;
            long v28;
            long v33;
            long v34;
            long v38;
            int v40;
            long v42;
            long v47;
            long v48;
            long v52;
            int v54;
            long v56;
            long v61;
            long v62;
            long v64;
            long v67;
            long v75;
            long v82;
            long v90;
            long v93;
            long v95;
            long v101;
            long v104;
            long v107;
            long v117;
            long v119;
            long v127;
            long v129;
            long v133;
            long v135;
            long v137;
            long v140;
            long v145;
            long v155;
            long v158;
            long v167;
            long v169;
            long v173;
            long v176;
            long v179;
            long v189;
            long v191;
            long v199;
            long v201;
            long v205;
            long v209;
            int v211;
            long v213;
            long v219;
            long v220;
            long v223;
            long v226;
            long v228;
            long v234;
            long v242;
            long v252;
            long v254;
            long v258;
            long v260;
            long v266;
            long v267;
            long v271;
            long v274;
            long v276;
            long v279;
            long v285;
            long v294;
            long v304;
            long v306;
            long v310;
            long v322;
            long v323;
            long v324;
            long v325;

        if (((int)(NativeSupport.raw(26296, v322))) == 0) {
            v64 = Object.lookup();
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v75 = MethodType.methodType();
            v64.findStatic();
            v82 = new Class[4];
            v82[0] = Object.class;
            v82[1] = Object.class;
            v90 = GetStaticObjectField(Long.class);
            v82[2] = v90;
            v82[3] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v64;
            v95[1] = "o";
            v95[2] = v93;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 26296, v101);
        }
        v14 = new Object[4];
        v14[0] = arg0;
        v14[1] = arg3;
        v19 = Long.valueOf();
        v14[2] = v19;
        v20 = Long.valueOf();
        v14[3] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.intValue();
        if (((int)(NativeSupport.raw(26298, v322))) == 0) {
            v324 = Object.lookup();
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v323 = MethodType.methodType();
            return false;
            v323 = v324.findStatic();
            v117 = new Class[4];
            v117[0] = Object.class;
            v119 = env;
            NativeSupport.raw(a1, v117, 1, Object.class);
            v117[2] = Long.TYPE;
            v117[3] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v324;
            v129[1] = "o";
            v129[2] = v127;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 26298, v133);
        }
        v28 = new Object[4];
        v28[0] = arg1;
        v28[1] = arg3;
        v33 = Long.valueOf();
        v28[2] = v33;
        v34 = Long.valueOf();
        v28[3] = v34;
        v38 = InternalUtil.invokeSpread();
        v40 = v38.intValue();
        if (((int)(NativeSupport.raw(26299, v322))) == 0) {
            v135 = Object.lookup();
            return false;
            v137 = new Class[3];
            v140 = env;
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v145 = MethodType.methodType();
            v323 = v135.findStatic();
            v155 = new Class[4];
            v155[0] = Object.class;
            v158 = env;
            NativeSupport.raw(a1, v155, 1, Object.class);
            v155[2] = Long.TYPE;
            v155[3] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v135;
            v169[1] = "o";
            v169[2] = v167;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 26299, v173);
        }
        v42 = new Object[4];
        v42[0] = arg0;
        v42[1] = arg4;
        v47 = Long.valueOf();
        v42[2] = v47;
        v48 = Long.valueOf();
        v42[3] = v48;
        v52 = InternalUtil.invokeSpread();
        v54 = v52.intValue();
        if (((int)(NativeSupport.raw(26300, v322))) == 0) {
            v324 = Object.lookup();
            v176 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v323 = MethodType.methodType();
            return false;
            v323 = v324.findStatic();
            v189 = new Class[4];
            v189[0] = Object.class;
            v191 = env;
            NativeSupport.raw(a1, v189, 1, Object.class);
            v189[2] = Long.TYPE;
            v189[3] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v324;
            v201[1] = "o";
            v201[2] = v199;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 26300, v205);
        }
        v56 = new Object[4];
        v56[0] = arg1;
        v56[1] = arg4;
        v61 = Long.valueOf();
        v56[2] = v61;
        v62 = Long.valueOf();
        v56[3] = v62;
        v209 = InternalUtil.invokeSpread();
        v211 = v209.intValue();
        if (((int)(NativeSupport.raw(26301, v322))) == 0) {
            v274 = Object.lookup();
            return false;
            v276 = new Class[3];
            v279 = env;
            NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
            v276[1] = String.class;
            v276[2] = MethodType.class;
            v285 = MethodType.methodType();
            v324 = v274.findStatic();
            v294 = new Class[4];
            v294[0] = Object.class;
            v294[1] = Object.class;
            v294[2] = Long.TYPE;
            v294[3] = Long.TYPE;
            v304 = MethodType.methodType();
            v306 = new Object[3];
            v306[0] = v274;
            v306[1] = "o";
            v306[2] = v304;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 26301, v310);
        }
        v213 = new Object[4];
        v213[0] = arg0;
        v213[1] = arg2;
        v219 = Long.valueOf();
        v213[2] = v219;
        v220 = Long.valueOf();
        v213[3] = v220;
        v223 = InternalUtil.invokeSpread();
        v323 = v223.intValue();
        if (((int)(NativeSupport.raw(26303, v322))) == 0) {
            v226 = Object.lookup();
            return false;
            v228 = new Class[3];
            v228[0] = MethodHandles.Lookup.class;
            v228[1] = String.class;
            v228[2] = MethodType.class;
            v234 = MethodType.methodType();
            return false;
            v325 = v226.findStatic();
            v242 = new Class[4];
            v242[0] = Object.class;
            v242[1] = Object.class;
            v242[2] = Long.TYPE;
            v242[3] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v226;
            v254[1] = "o";
            v254[2] = v252;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 26303, v258);
        }
        v260 = new Object[4];
        v260[0] = arg1;
        v260[1] = arg2;
        v266 = Long.valueOf();
        v260[2] = v266;
        v267 = Long.valueOf();
        v260[3] = v267;
        v271 = InternalUtil.invokeSpread();
        v271.intValue();
    }

    // native EA: 0x46ef3d786370  ((Ljava/util/List;Ljava/util/Set;La/CU;)Ljava/util/List;)
    // lift confidence: low
    private static List v(List arg0, Set arg1, CU arg2) {
            long v11;
            long v14;
            long v18;
            long v23;
            long v24;
            long v30;
            int v34;
            int v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v53;
            long v63;
            long v65;
            long v71;
            long v73;
            long v78;
            long v79;
            long v83;
            long v87;
            long v103;
            long v105;
            long v112;
            long v117;
            long v127;
            long v129;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            int v150;
            long v164;
            long v166;
            long v173;
            long v178;
            long v187;
            long v189;
            long v195;
            long v197;
            long v202;
            long v203;
            long v207;
            int v228;
            long v249;
            long v251;
            long v254;
            long v259;
            long v273;
            long v275;
            long v281;
            long v289;
            long v290;
            long v291;
            long v293;
            long v294;
            long v295;
            long v303;
            long v304;
            long v330;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = o1.a ^ 0x5BC8689CD1AB;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v14 = new ArrayList();
        if (v14 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v14 == 0) {
            // goto LABEL_207;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(26305, v289))) == 0) {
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
            if (o1.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v290 = v249.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v291 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v291[0] = Long.TYPE;
            v291[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v275 = new Object[3];
            v275[0] = v249;
            v275[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v275[2] = v273;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v289 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v289 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v281 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 26305, v281);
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
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (0xC15FD30B76F03697 == 0) {
            // goto LABEL_207;
        }
        v295 = 0xC15FD30B76F03697.length;
        v303 = v295;
        if (((int)v295) > 0) {
            v30 = 0;
            // label LABEL_25:
            v293 = 0;
            v295 = v30;
            if (0xC15FD30B76F03697 == 0) {
                // goto LABEL_207;
            }
            v35 = 0xC15FD30B76F03697.length;
            if ((((int)v295) >= v35) || (((int)v295) < 0)) {
                // label LABEL_208:
                // goto LABEL_4;
            }
            v36 = 0xC15FD30B76F03697[0];
            if (((int)(NativeSupport.raw(26306, v289))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v38 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v40 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v40[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v40[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v40[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v47 = MethodType.methodType();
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
                v304 = v38.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v53 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v53[0] = Object.class;
                v53[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v53[2] = Long.TYPE;
                v53[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v63 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v65 = new Object[3];
                v65[0] = v38;
                v65[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v65[2] = v63;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v289 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v289 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v71 = NewGlobalRef(v289);
                v289 = sub_46EF4360ED20(a1, 26306, v71);
            }
            v73 = new Object[4];
            v73[0] = arg2;
            v73[1] = v36;
            v78 = Long.valueOf();
            v73[2] = v78;
            v79 = Long.valueOf();
            v73[3] = v79;
            v83 = InternalUtil.invokeSpread();
            v87 = new HashSet();
            if (v87 != 0) {
                if (v87 != 0) {
                    super.<init>();
                    v294 = arg0.iterator();
                    while (1) {
                        v293 = v293;
                        if (self.hasNext == 0) {
                            break;
                        }
                        if (v294 == 0) {
                            // goto LABEL_207;
                        }
                        v294 = (int)(v294.hasNext());
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (((int)v294) == 0) {
                            if (((int)(NativeSupport.raw(26309, v289))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v164 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v166 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v166[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v166[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v166[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v173 = MethodType.methodType();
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
                                v290 = v164.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v178 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v178[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v178[1] = Long.TYPE;
                                v178[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v187 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v189 = new Object[3];
                                v189[0] = v164;
                                v189[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                v189[2] = v187;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v289 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v289 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v195 = NewGlobalRef(v289);
                                v289 = sub_46EF4360ED20(a1, 26309, v195);
                            }
                            v197 = new Object[3];
                            v197[0] = v87;
                            v202 = Long.valueOf();
                            v197[1] = v202;
                            v203 = Long.valueOf();
                            v197[2] = v203;
                            v207 = InternalUtil.invokeSpread();
                            if (v207 == 0) {
                                // goto LABEL_207;
                            }
                            v294 = v207.iterator();
                            while (1) {
                                if (self.hasNext == 0) {
                                    break;
                                }
                                if (v294 == 0) {
                                    // goto LABEL_207;
                                }
                                v294 = (int)(v294.hasNext());
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (((int)v294) == 0) {
                                    v34 = v293 + 1;
                                    if (v34 >= 0x100) {
        }
                                    v294 = v30 + 1;
                                    v295 = v303;
                                    v30 = (int)(v30 + 1);
                                    if ((v30 + 1) != ((int)v303)) {
                                        // goto LABEL_25;
                                    }
                                    // goto LABEL_238;
                                }
                                if (self.next == 0) {
                                    // goto LABEL_4;
                                }
                                if (v294 == 0) {
                                    // goto LABEL_207;
                                }
                                v294 = v294.next();
                                if ((v294 instanceof W5) == 0) {
                                    // goto LABEL_242;
                                }
                                v295 = o1.s(v294);
                                if (v14 == 0) {
                                    // goto LABEL_207;
                                }
                                v294 = v14.add(v295);
                                v228 = v293 + 1;
                                if (v228 >= 0x100) {
        }
                                continue;
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                        }
                        if (self.next == 0) {
                            // goto LABEL_4;
                        }
                        if (v14 == 0) {
                            // goto LABEL_207;
                        }
                        v294 = v14.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (wX.class == 0) {
                            // goto LABEL_4;
                        }
                        if ((v294 instanceof wX) == 0) {
                            // label LABEL_242:
                            // goto LABEL_208;
                        }
                        if (((int)(NativeSupport.raw(26308, v289))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v103 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v105 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v105[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v105[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v105[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v112 = MethodType.methodType();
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
                            v330 = v103.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v117 = new Class[4];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v117[0] = Object.class;
                            v117[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v117[2] = Long.TYPE;
                            v117[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v127 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v129 = new Object[3];
                            v129[0] = v103;
                            v129[1] = "o";
                            v129[2] = v127;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v289 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v289 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v135 = NewGlobalRef(v289);
                            v289 = sub_46EF4360ED20(a1, 26308, v135);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v137 = new Object[4];
                        v137[0] = v294;
                        v137[1] = 0xC15FD30B76F03697;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v142 = Long.valueOf();
                        v137[2] = v142;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v143 = Long.valueOf();
                        v137[3] = v143;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v147 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Set.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.contains == 0) {
                            // goto LABEL_4;
                        }
                        if (v36 == 0) {
                            // goto LABEL_207;
                        }
                        v294 = v36.contains(v147);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)v294) == 0) {
                            if (self.add == 0) {
                                // goto LABEL_4;
                            }
                            if (v87 == 0) {
                                // goto LABEL_207;
                            }
                            v294 = v87.add(v294);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                        }
                        if (((int)v87) >= 0xFF) {
                        } else {
                            v150 = v87 + 1;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_4;
                        }
                    }
                    // goto LABEL_4;
                    // goto LABEL_207;
                    // goto LABEL_4;
                }
                // label LABEL_207:
                // goto LABEL_208;
            }
            // goto LABEL_4;
        }
        // label LABEL_238:
        if (0 != 0) {
            PopLocalFrame(v14, v30);
        }
    }

    // native EA: 0x46ef3d789610  ((La/W5;La/iq;)La/W5;)
    // lift confidence: low
    private static W5 s(W5 arg0, iq arg1) {
        // assembly fallback; JNI calls observed: AllocObject x4, CallNonvirtualVoidMethodA x4, ExceptionCheck x176, GetArrayLength x1, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x49, IsSameObject x1, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, ReleasePrimitiveArrayCritical x1, SetObjectArrayElement x206, Throw x1, ThrowNew x1
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3d7937e0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v22;
            long v24;
            long v27;
            long v31;
            long v39;
            long v43;
            long v45;
            long v50;
            long v56;
            long v64;

        if (((int)(NativeSupport.raw(26333, v64))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v31 = env;
            NativeSupport.raw(a1, v27, 1, String.class);
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v43 = new Class[1];
            v43[0] = o1.class;
            v45 = MethodType.methodType();
            v50 = new Object[8];
            v50[0] = v10;
            v50[1] = "toString";
            v50[2] = v45;
            v50[3] = o1.class;
            v50[4] = "ol;OJ;Oe";
            v50[5] = v18;
            v50[6] = v22;
            v50[7] = v24;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 26333, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d794200  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v25;
            long v26;
            long v29;
            long v38;
            long v45;
            long v47;
            long v52;
            long v58;
            long v64;

        if (((int)(NativeSupport.raw(26335, v64))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = o1.class;
            v47 = MethodType.methodType();
            v52 = new Object[8];
            v52[0] = v12;
            v52[1] = "hashCode";
            v52[2] = v47;
            v52[3] = o1.class;
            v52[4] = "ol;OJ;Oe";
            v52[5] = v20;
            v52[6] = v25;
            v52[7] = v26;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 26335, v58);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3d794cf0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v23;
            long v28;
            long v29;
            long v32;
            long v36;
            long v44;
            long v52;
            long v56;
            long v58;
            long v64;
            long v71;
            long v75;

        if (((int)(NativeSupport.raw(26336, v71))) == 0) {
            v14 = Object.lookup();
            return false;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v36 = env;
            NativeSupport.raw(a1, v32, 1, String.class);
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v44 = MethodType.methodType();
            return false;
            v75 = v14.findStatic();
            v52 = new Class[2];
            v52[0] = o1.class;
            v52[0] = /*value unresolved*/ null;
            v56 = MethodType.methodType();
            v58 = new Object[8];
            v58[0] = v14;
            v58[1] = "equals";
            v58[2] = v56;
            v58[3] = o1.class;
            v58[4] = "ol;OJ;Oe";
            v58[5] = v23;
            v58[6] = v28;
            v58[7] = v29;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 26336, v64);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3d795820  (()La/W5;)
    // lift confidence: high
    public W5 ol() {
            return self.ol;
    }

    // native EA: 0x46ef3d795920  (()Ljava/util/Map;)
    // lift confidence: high
    public Map OJ() {
            return self.OJ;
    }

    // native EA: 0x46ef3d795a20  (()Ljava/util/Map;)
    // lift confidence: high
    public Map Oe() {
            return self.Oe;
    }

    // native EA: 0x46ef3d795b20  ((La/CU;La/wX;)I)
    // lift confidence: medium
    private static int lambda$runs$2(CU arg0, wX arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v27;
            long v35;
            long v42;
            long v50;
            long v53;
            long v55;
            long v61;
            long v65;

        if (((int)(NativeSupport.raw(26339, v65))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v24.findStatic();
            v42 = new Class[4];
            v42[0] = Object.class;
            v42[1] = Object.class;
            v50 = GetStaticObjectField(Long.class);
            v42[2] = v50;
            v42[3] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v24;
            v55[1] = "o";
            v55[2] = v53;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 26339, v61);
        }
        v11 = new Object[4];
        v11[0] = arg1;
        v11[1] = arg0;
        v16 = Long.valueOf();
        v11[2] = v16;
        v17 = Long.valueOf();
        v11[3] = v17;
        v21 = InternalUtil.invokeSpread();
            return v21.intValue();
    }

    // native EA: 0x46ef3d796530  ((La/CU;La/wX;)I)
    // lift confidence: medium
    private static int lambda$runs$1(CU arg0, wX arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v27;
            long v35;
            long v42;
            long v50;
            long v53;
            long v55;
            long v61;
            long v65;

        if (((int)(NativeSupport.raw(26340, v65))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v24.findStatic();
            v42 = new Class[4];
            v42[0] = Object.class;
            v42[1] = Object.class;
            v50 = GetStaticObjectField(Long.class);
            v42[2] = v50;
            v42[3] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v24;
            v55[1] = "o";
            v55[2] = v53;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 26340, v61);
        }
        v11 = new Object[4];
        v11[0] = arg1;
        v11[1] = arg0;
        v16 = Long.valueOf();
        v11[2] = v16;
        v17 = Long.valueOf();
        v11[3] = v17;
        v21 = InternalUtil.invokeSpread();
            return v21.intValue();
    }

    // native EA: 0x46ef3d796f40  ((La/CU;La/wX;)I)
    // lift confidence: medium
    private static int lambda$runs$0(CU arg0, wX arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v27;
            long v35;
            long v42;
            long v50;
            long v53;
            long v55;
            long v61;
            long v65;

        if (((int)(NativeSupport.raw(26342, v65))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v24.findStatic();
            v42 = new Class[4];
            v42[0] = Object.class;
            v42[1] = Object.class;
            v50 = GetStaticObjectField(Long.class);
            v42[2] = v50;
            v42[3] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v24;
            v55[1] = "o";
            v55[2] = v53;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 26342, v61);
        }
        v11 = new Object[4];
        v11[0] = arg1;
        v11[1] = arg0;
        v16 = Long.valueOf();
        v11[2] = v16;
        v17 = Long.valueOf();
        v11[3] = v17;
        v21 = InternalUtil.invokeSpread();
            return v21.intValue();
    }

    // native EA: 0x46ef3d797950  ((Ljava/lang/Long;)Ljava/util/List;)
    // lift confidence: low
    private static List lambda$sections$0(Long arg0) {
            long v4;

        v4 = new ArrayList();
        if (v4 != 0) {
            super.<init>();
        }
            return v4 = new ArrayList();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d797a00  ((JJ)I)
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
        if (o1.class == 0) {
            // goto LABEL_138;
        }
        if (o1.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (o1.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= o1.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (o1.c[0] != 0) {
            // goto LABEL_7;
        }
        if (o1.class == 0) {
            // goto LABEL_138;
        }
        if (o1.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (o1.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= o1.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((o1.b[0] != 0) && ((o1.b[0] instanceof String) != 0)) {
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
                    v62 = ((-61) + ((v5 >> 35) & 0x7F)) + ((((-61) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = o1.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (o1.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = o1.b[0].toCharArray();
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
                        if (o1.class == 0) {
                            break;
                        }
                        if (o1.c == 0) {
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
                        if (o1.c == 0) {
                            // goto LABEL_135;
                        }
                        o1.c[(int)v6] = v50;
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

    // native EA: 0x46ef3d798a20  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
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
            long v89;
            long v91;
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
            long v200;
            long v201;
            long v202;
            long v203;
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
            Object[] v271 = new Object[3];
            Object[] v273 = new Object[3];
            Object[] v275 = new Object[3];
            Object[] v277 = new Object[4];
            Object[] v279 = new Object[5];
            Object[] v282 = new Object[5];
            Object[] v285 = new Object[5];
            Object[] v288 = new Object[5];
            Object[] v291 = new Object[5];
            Object[] v294 = new Object[5];
            Object[] v297 = new Object[5];
            Object[] v300 = new Object[5];
            Object[] v303 = new Object[8];
            Object[] v306 = new Object[8];
            Object[] v309 = new Object[8];
            Object[] v342 = new Object[8];
            Object[] v345 = new Object[4];
            Object[] v346 = new Object[4];
            Object[] v347 = new Object[7];
            Object[] v349 = new Object[8];
            Object[] v351 = new Object[6];
            Object[] v352 = new Object[6];
            Object[] v353 = new Object[11];
            Object[] v355 = new Object[11];

        if (((int)(NativeSupport.raw(26346, v217))) != 0) {
            if (o1.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x250069004A0048);
            v217 = v46.intern();
            v48 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(env, 26346, v48);
            if (o1.b != 0) {
                // label LABEL_7:
                o1.b[0] = v217;
                if (((int)(NativeSupport.raw(26348, v216))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x43002700570031);
                    v216 = v50.intern();
                    v52 = NewGlobalRef(v216);
                    v216 = sub_46EF4360ED20(env, 26348, v52);
                }
                o1.b[1] = v216;
                o1.b[2] = Long.TYPE;
                if (((int)(NativeSupport.raw(26349, v215))) != 0) {
                    if (o1.c != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v215 = v53.intern();
                    v55 = NewGlobalRef(v215);
                    v215 = sub_46EF4360ED20(env, 26349, v55);
                    if (o1.c != 0) {
                        // label LABEL_20:
                        o1.c[2] = v215;
                        if (((int)(NativeSupport.raw(26350, v214))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0xD004C00450029);
                            v214 = v56.intern();
                            v58 = NewGlobalRef(v214);
                            v214 = sub_46EF4360ED20(env, 26350, v58);
                        }
                        o1.b[3] = v214;
                        if (((int)(NativeSupport.raw(26351, v213))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x750050004B002E);
                            v213 = v59.intern();
                            v61 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 26351, v61);
                        }
                        o1.b[4] = v213;
                        o1.b[5] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(26353, v212))) != 0) {
                            if (o1.c != 0) {
                                // label LABEL_36:
                                o1.c[5] = v212;
                                if (((int)(NativeSupport.raw(26354, v211))) != 0) {
                                } else {
                                    __rdtsc();
                                    v65 = NativeSupport.newString(&0x72003000250040);
                                    v211 = v65.intern();
                                    v67 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 26354, v67);
                                }
                                o1.b[6] = v211;
                                if (((int)(NativeSupport.raw(26355, v210))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0x720003002E0035);
                                    v210 = v68.intern();
                                    v70 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(env, 26355, v70);
                                }
                                o1.b[7] = v210;
                                if (((int)(NativeSupport.raw(26356, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0xD0008001D007D);
                                    v209 = v71.intern();
                                    v73 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 26356, v73);
                                }
                                o1.b[8] = v209;
                                if (((int)(NativeSupport.raw(26357, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x4A0005001B0009);
                                    v208 = v74.intern();
                                    v76 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 26357, v76);
                                }
                                o1.b[9] = v208;
                                if (((int)(NativeSupport.raw(26358, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v77 = NativeSupport.newString(stack);
                                    v207 = v77.intern();
                                    v79 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 26358, v79);
                                }
                                o1.b[10] = v207;
                                if (((int)(NativeSupport.raw(26360, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v80 = NativeSupport.newString(stack);
                                    v206 = v80.intern();
                                    v82 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 26360, v82);
                                }
                                o1.b[11] = v206;
                                if (((int)(NativeSupport.raw(26361, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    v83 = NativeSupport.newString(&0x730053005C0036);
                                    v205 = v83.intern();
                                    v85 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 26361, v85);
                                }
                                o1.b[12] = v205;
                                if (((int)(NativeSupport.raw(26362, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    v86 = NativeSupport.newString(&0x5D005F000A006E);
                                    v204 = v86.intern();
                                    v88 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 26362, v88);
                                }
                                o1.b[13] = v204;
                                if (((int)(NativeSupport.raw(26363, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x3E002C0079000F);
                                    v203 = v89.intern();
                                    v91 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 26363, v91);
                                }
                                o1.b[14] = v203;
                                o1.b[15] = Double.TYPE;
                                if (((int)(NativeSupport.raw(26365, v202))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v202 = v42.intern();
                                    v44 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 26365, v44);
                                }
                                if (o1.c != 0) {
                                    o1.c[15] = v202;
                                    if (((int)(NativeSupport.raw(26366, v201))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(stack);
                                        v201 = v92.intern();
                                        v94 = NewGlobalRef(v201);
                                        v201 = sub_46EF4360ED20(env, 26366, v94);
                                    }
                                    o1.b[16] = v201;
                                    if (((int)(NativeSupport.raw(26367, v200))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v200 = v96.intern();
                                        v98 = NewGlobalRef(v200);
                                        v200 = sub_46EF4360ED20(env, 26367, v98);
                                    }
                                    o1.b[17] = v200;
                                    if (((int)(NativeSupport.raw(26369, v199))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v199 = v100.intern();
                                        v102 = NewGlobalRef(v199);
                                        v199 = sub_46EF4360ED20(env, 26369, v102);
                                    }
                                    o1.b[18] = v199;
                                    if (((int)(NativeSupport.raw(26372, v198))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v198 = v104.intern();
                                        v106 = NewGlobalRef(v198);
                                        v198 = sub_46EF4360ED20(env, 26372, v106);
                                    }
                                    o1.b[19] = v198;
                                    if (((int)(NativeSupport.raw(26374, v197))) != 0) {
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
                                        v197 = v108.intern();
                                        v110 = NewGlobalRef(v197);
                                        v197 = sub_46EF4360ED20(env, 26374, v110);
                                    }
                                    o1.b[20] = v197;
                                    if (((int)(NativeSupport.raw(26377, v196))) != 0) {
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
                                        v112 = NativeSupport.newString(&0x5200470017001C);
                                        v196 = v112.intern();
                                        v114 = NewGlobalRef(v196);
                                        v196 = sub_46EF4360ED20(env, 26377, v114);
                                    }
                                    o1.b[21] = v196;
                                    if (((int)(NativeSupport.raw(26380, v195))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v195 = v116.intern();
                                        v118 = NewGlobalRef(v195);
                                        v195 = sub_46EF4360ED20(env, 26380, v118);
                                    }
                                    o1.b[22] = v195;
                                    if (((int)(NativeSupport.raw(26383, v194))) != 0) {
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
                                        v120 = NativeSupport.newString(stack);
                                        v194 = v120.intern();
                                        v122 = NewGlobalRef(v194);
                                        v194 = sub_46EF4360ED20(env, 26383, v122);
                                    }
                                    o1.b[23] = v194;
                                    if (((int)(NativeSupport.raw(26386, v193))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v193 = v124.intern();
                                        v126 = NewGlobalRef(v193);
                                        v193 = sub_46EF4360ED20(env, 26386, v126);
                                    }
                                    o1.b[24] = v193;
                                    if (((int)(NativeSupport.raw(26390, v192))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v192 = v128.intern();
                                        v130 = NewGlobalRef(v192);
                                        v192 = sub_46EF4360ED20(env, 26390, v130);
                                    }
                                    o1.b[25] = v192;
                                    if (((int)(NativeSupport.raw(26392, v191))) != 0) {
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
                                        v132 = NativeSupport.newString(&0x42006B00240077);
                                        v191 = v132.intern();
                                        v134 = NewGlobalRef(v191);
                                        v191 = sub_46EF4360ED20(env, 26392, v134);
                                    }
                                    o1.b[26] = v191;
                                    if (((int)(NativeSupport.raw(26396, v190))) != 0) {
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
                                        v136 = NativeSupport.newString(stack);
                                        v190 = v136.intern();
                                        v138 = NewGlobalRef(v190);
                                        v190 = sub_46EF4360ED20(env, 26396, v138);
                                    }
                                    o1.b[27] = v190;
                                    if (((int)(NativeSupport.raw(26399, v189))) != 0) {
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
                                        v140 = NativeSupport.newString(&0x10004D003C007B);
                                        v189 = v140.intern();
                                        v142 = NewGlobalRef(v189);
                                        v189 = sub_46EF4360ED20(env, 26399, v142);
                                    }
                                    o1.b[28] = v189;
                                    if (((int)(NativeSupport.raw(26403, v188))) != 0) {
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
                                        v188 = v144.intern();
                                        v146 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 26403, v146);
                                    }
                                    o1.b[29] = v188;
                                    if (((int)(NativeSupport.raw(26406, v187))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v187 = v148.intern();
                                        v150 = NewGlobalRef(v187);
                                        v187 = sub_46EF4360ED20(env, 26406, v150);
                                    }
                                    o1.b[30] = v187;
                                    if (((int)(NativeSupport.raw(26409, v186))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v186 = v152.intern();
                                        v154 = NewGlobalRef(v186);
                                        v186 = sub_46EF4360ED20(env, 26409, v154);
                                    }
                                    o1.b[31] = v186;
                                    if (((int)(NativeSupport.raw(26411, v185))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v185 = v156.intern();
                                        v158 = NewGlobalRef(v185);
                                        v185 = sub_46EF4360ED20(env, 26411, v158);
                                    }
                                    o1.b[32] = v185;
                                    if (((int)(NativeSupport.raw(26440, v184))) != 0) {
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
                                        v184 = v160.intern();
                                        v162 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 26440, v162);
                                    }
                                    o1.b[33] = v184;
                                    if (((int)(NativeSupport.raw(26441, v183))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v183 = v164.intern();
                                        v166 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 26441, v166);
                                    }
                                    o1.b[34] = v183;
                                    if (((int)(NativeSupport.raw(26442, v182))) != 0) {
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
                                        v168 = NativeSupport.newString(stack);
                                        v182 = v168.intern();
                                        v170 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 26442, v170);
                                    }
                                    o1.b[35] = v182;
                                    if (((int)(NativeSupport.raw(26443, v181))) != 0) {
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
                                        v172 = NativeSupport.newString(stack);
                                        v181 = v172.intern();
                                        v174 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 26443, v174);
                                    }
                                    o1.b[36] = v181;
                                    if (((int)(NativeSupport.raw(26444, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v180 = v176.intern();
                                        v178 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 26444, v178);
                                    }
                                    o1.b[37] = v180;
                                    return;
                                }
                                // label LABEL_147:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v212 = v62.intern();
                            v64 = NewGlobalRef(v212);
                            v212 = sub_46EF4360ED20(env, 26353, v64);
                            if (o1.c != 0) {
                                // goto LABEL_36;
                            }
                        }
                        // goto LABEL_147;
                    }
                }
                // goto LABEL_147;
            }
        }
        // goto LABEL_147;
    }

    // native EA: 0x46ef3d79cba0  ((JJ)Ljava/lang/Class;)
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

        v53 = o1.a(arg0);
        v54 = v53;
        if (o1.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= o1.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((o1.b[0] == 0) || (v15 = o1.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((o1.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (o1.class == 0) {
            // goto LABEL_41;
        }
        if (o1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (o1.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, o1.class, o1.c);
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
        if (o1.class == 0) {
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
        if (o1.class == 0) {
            // goto LABEL_41;
        }
        if (o1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, o1.class, o1.b);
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

    // native EA: 0x46ef3d79d380  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d79d800  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        v30 = o1.a(arg0);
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
                if (o1.class == 0) {
                    // goto LABEL_4;
                }
                if (o1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = o1.b(v30);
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

    // native EA: 0x46ef3d79dbe0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        v150 = o1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (o1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (o1.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= o1.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (o1.b[0] != 0) {
            v16 = o1.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (o1.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (o1.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < o1.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (o1.c[0] != 0) {
                        v150 = o1.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (o1.c[0] != 0) {
                            v150 = o1.c[0].substring(v151);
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
                            if (o1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (o1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = o1.b(v150);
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
                            if (o1.c[0] != 0) {
                                v150 = o1.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (o1.c[0] != 0) {
                                    v150 = o1.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (o1.c[0] != 0) {
                                        v150 = o1.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = o1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (o1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = o1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (o1.b == 0) {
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
                                                if (o1.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                o1.b[(int)v151] = v124;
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
                                                        if (o1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (o1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = o1.b(v150);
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
                                            if (o1.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = o1.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(26428, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 26428, v94);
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
                                                if (((int)(NativeSupport.raw(26429, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 26429, v148);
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
                                            if (o1.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = o1.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = o1.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (o1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (o1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = o1.b(&0x417E461704E73);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = o1.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (o1.class == 0) {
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
        v108 = o1.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (o1.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = o1.b[0].getKey();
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

    // native EA: 0x46ef3d79fbc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d7a0340  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        v37 = o1.a(arg0);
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
                if (o1.class == 0) {
                    // goto LABEL_4;
                }
                if (o1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = o1.b(v37);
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

    // native EA: 0x46ef3d7a07a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.a == 0) {
            // goto LABEL_4;
        }
        v315 = o1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (o1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (o1.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= o1.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((o1.b[0] == 0) || (v16 = o1.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = o1.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (o1.b[0] != 0) {
                v315 = o1.b[0].getKey();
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
        if (o1.class == 0) {
            // goto LABEL_4;
        }
        if (o1.b == 0) {
            // goto LABEL_4;
        }
        v315 = o1.b(v315);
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
                if (o1.class == 0) {
                    // goto LABEL_4;
                }
                if (o1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = o1.b(v315);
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
        if (o1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (o1.a == 0) {
                // goto LABEL_4;
            }
            v315 = o1.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(26430, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 26430, v105);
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
                v315 = o1.b(&0x417E461704E73);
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
                            if (o1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (o1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = o1.b(v315);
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
                        if (o1.b == 0) {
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
                        if (o1.b == 0) {
                            // goto LABEL_289;
                        }
                        o1.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(26431, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 26431, v172);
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
                        if (((int)(NativeSupport.raw(26432, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 26432, v197);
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
                        if (o1.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = o1.b[0].getName();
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
                        if (o1.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = o1.b[0].getName();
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
                                if (((int)(NativeSupport.raw(26433, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 26433, v223);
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
                        if (o1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (o1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = o1.b(&0x417E461704E73);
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
            if (o1.class == 0) {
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

    // native EA: 0x46ef3d7a3cc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 236)) > 0x10) || (, !(_bittest(&73729, (int)(v139 + 20))))) {
            if (((int)v139) != 112) {
                if (o1.class == 0) {
                    // goto LABEL_19;
                }
                if (o1.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (o1.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, o1.class, o1.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (o1.b == 0) {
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
                v139 = NativeSupport.raw(a1, o1.class, o1.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (o1.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, o1.class, o1.a, arg4);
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
                                    if (v139 == 104) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 111) {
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
        if (o1.class == 0) {
            // goto LABEL_19;
        }
        if (o1.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, o1.class, o1.c, arg4);
        v20 = env;
        if (o1.b == 0) {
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
        v139 = NativeSupport.raw(a1, o1.class, o1.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (o1.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, o1.class, o1.a, arg4);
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
                            case 236:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 252:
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
        if (((int)(NativeSupport.raw(26434, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 26434, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(26435, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 26435, v111);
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
        if (((int)(NativeSupport.raw(26436, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 26436, v114);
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

    // native EA: 0x46ef3d7a5ad0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = o1.a(arg0);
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

    // native EA: 0x46ef3d7a6150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (o1.class == 0) {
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
        if (o1.class == 0) {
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
        if (((int)(NativeSupport.raw(26437, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 26437, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(26438, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 26438, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(26439, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 26439, v79);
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
            super.<init>(v86, o1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d7a7300  (()V)
    // lift confidence: high
    private static void _b2b47cbbeb675e192d2a21eab7b321eb() {
            long v21;
            long v22;
            long v27;
            long v32;
            long v37;
            long v49;
            long v52;
            Object[] v63 = new Object[5];

        v49 = Object.lookup();
        if (v49 != 0) {
            v49 = v49.lookupClass();
            v49 = odd.Rd(v49);
            o1.a = v49;
            v49 = 38;
            v49 = new Object[(int)v49];
            if (v49 == 0) {
                return;
            }
            o1.b = v49;
            v49 = 38;
            v49 = new String[(int)v49];
            if (v49 == 0) {
                return;
            }
            o1.c = v49;
            o1.a();
            v49 = 4;
            v21 = new int[][(int)v49];
            if (v21 == 0) {
                return;
            }
            v52 = 2;
            v22 = new int[2];
            if (v22 == 0) {
                return;
            }
            if ((0 < v22.length) && (0 >= 0)) {
                NativeSupport.setIntArrayRegion(v22, 0, 1, stack);
                if ((1 < v22.length) && (1 >= 0)) {
                    NativeSupport.setIntArrayRegion(v22, 1, 1, &(-1));
                    v21[0] = v22;
                    v52 = 2;
                    v27 = new int[2];
                    if (v27 == 0) {
                        return;
                    }
                    if ((0 < v27.length) && (0 >= 0)) {
                        NativeSupport.setIntArrayRegion(v27, 0, 1, &(-1));
                        if ((1 < v27.length) && (1 >= 0)) {
                            NativeSupport.setIntArrayRegion(v27, 1, 1, &0);
                            v21[1] = v27;
                            v52 = 2;
                            v32 = new int[2];
                            if (v32 == 0) {
                                return;
                            }
                            if ((0 < v32.length) && (0 >= 0)) {
                                NativeSupport.setIntArrayRegion(v32, 0, 1, &0);
                                if ((1 < v32.length) && (1 >= 0)) {
                                    NativeSupport.setIntArrayRegion(v32, 1, 1, &(-1));
                                    v21[2] = v32;
                                    v52 = 2;
                                    v37 = new int[2];
                                    if (v37 == 0) {
                                        return;
                                    }
                                    if ((0 < v37.length) && (0 >= 0)) {
                                        NativeSupport.setIntArrayRegion(v37, 0, 1, &0);
                                        if ((1 < v37.length) && (1 >= 0)) {
                                            NativeSupport.setIntArrayRegion(v37, 1, 1, &0);
                                            v21[3] = v37;
                                            o1.p = v21;
                                            return;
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

}
