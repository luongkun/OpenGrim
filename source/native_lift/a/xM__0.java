package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xM
public class xM {

    private static Pattern z; // Ljava/util/regex/Pattern;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public xM() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef429b69b0  ((La/Pg;)Ljava/util/List;)
    // lift confidence: low
    public static List d(Pg arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v27;
            long v32;
            long v33;
            long v37;
            long v46;
            long v48;
            long v54;
            long v59;
            long v68;
            long v70;
            long v71;
            long v76;
            long v78;
            long v83;
            long v84;
            long v88;
            long v91;
            long v93;
            long v100;
            long v104;
            long v113;
            long v115;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v133;
            long v135;
            long v142;
            long v146;
            long v155;
            long v157;
            long v161;
            long v163;
            long v168;
            long v169;
            long v173;
            int v177;
            long v184;
            long v186;
            long v193;
            long v198;
            long v204;
            long v207;
            long v209;
            long v215;
            long v217;
            long v219;
            long v225;
            long v230;
            long v233;
            long v241;
            long v243;
            long v244;
            long v249;
            long v254;
            long v255;
            long v258;
            long v260;
            long v265;
            long v266;
            long v270;
            long v273;
            long v275;
            long v282;
            long v287;
            long v296;
            long v298;
            long v304;
            long v314;
            long v315;
            long v319;
            long v321;
            long v322;

        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = xM.a ^ 0x157D5F0E4FCE;
        if (((int)(NativeSupport.raw(5861, v314))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v184 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v186 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v186[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v186[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v186[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v193 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v319 = v184.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v198 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v204 = GetStaticObjectField(Long.class);
            v198[0] = v204;
            v198[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v209 = new Object[3];
            v209[0] = v184;
            v209[1] = "\u00e7";
            v209[2] = v207;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v314 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v314 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v215 = NewGlobalRef(v314);
            v314 = sub_46EF4360ED20(a1, 5861, v215);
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
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v23 = new ArrayList();
        if (v23 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v23 == 0) {
            // goto LABEL_253;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(5864, v314))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v217 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v219 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v219[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v219[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v219[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v225 = MethodType.methodType();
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
            v217.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v230 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v233 = env;
            NativeSupport.raw(a1, v230, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v230[1] = Long.TYPE;
            v230[2] = Long.TYPE;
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
            v243[0] = v217;
            v244 = &aBxes[2];
            v243[1] = v244;
            v243[2] = v241;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v314 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v314 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v249 = NewGlobalRef(v314);
            v314 = sub_46EF4360ED20(a1, 5864, v249);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v27 = new Object[3];
        v27[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v32 = Long.valueOf();
        v27[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v33 = Long.valueOf();
        v27[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v37 = InternalUtil.invokeSpread();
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
        if (v37 == 0) {
            // label LABEL_253:
            // label LABEL_254:
            // goto LABEL_4;
        }
        v315 = v37.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v321 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_253;
            }
            v315 = (int)(v315.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v315) == 0) {
                // label LABEL_232:
                if (0 != 0) {
                    PopLocalFrame(v23);
                }
                return null;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_253;
            }
            v315 = v315.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Bd.class == 0) {
                // goto LABEL_4;
            }
            if ((v315 instanceof Bd) == 0) {
                // goto LABEL_254;
            }
            if (((int)(NativeSupport.raw(5867, v314))) == 0) {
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
                v48[0] = MethodHandles.Lookup.class;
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
                v54 = MethodType.methodType();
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
                v46.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v59 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v59[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v59[1] = Long.TYPE;
                v59[2] = Long.TYPE;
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
                v70[0] = v46;
                v71 = &aBxes[2];
                v70[1] = v71;
                v70[2] = v68;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v314 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v314 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v314);
                v314 = sub_46EF4360ED20(a1, 5867, v76);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v78 = new Object[3];
            v78[0] = v315;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v83 = Long.valueOf();
            v78[1] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v84 = Long.valueOf();
            v78[2] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v88 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.trim == 0) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_253;
            }
            v315 = v88.trim();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(5869, v314))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v91 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v93 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v93[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v93[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v93[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v100 = MethodType.methodType();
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
                v322 = v91.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v104 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v104[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v104[1] = Long.TYPE;
                v104[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v113 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v115 = new Object[3];
                v115[0] = v91;
                v115[1] = "\u00e7";
                v115[2] = v113;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v314 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v314 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v119 = NewGlobalRef(v314);
                v314 = sub_46EF4360ED20(a1, 5869, v119);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Object[3];
            v121[0] = v315;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v126 = Long.valueOf();
            v121[1] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = Long.valueOf();
            v121[2] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v131 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(5872, v314))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v133 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v135 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v135[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v135[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v135[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v142 = MethodType.methodType();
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
                v322 = v133.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v146 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v146[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v146[1] = Long.TYPE;
                v146[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v155 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v157 = new Object[3];
                v157[0] = v133;
                v157[1] = "\u00e7";
                v157[2] = v155;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v314 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v314 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v161 = NewGlobalRef(v314);
                v314 = sub_46EF4360ED20(a1, 5872, v161);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v163 = new Object[3];
            v163[0] = v131;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v168 = Long.valueOf();
            v163[1] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v169 = Long.valueOf();
            v163[2] = v169;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v173 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.toLowerCase == 0) {
                // goto LABEL_4;
            }
            if (v173 == 0) {
                // goto LABEL_253;
            }
            v315 = v173.toLowerCase();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v20 != 0) {
                // goto LABEL_232;
            }
            if (List.class == 0) {
                // goto LABEL_238;
            }
            if (self.add == 0) {
                // goto LABEL_238;
            }
            if (v23 == 0) {
                break;
            }
            v315 = v23.add(v315);
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (((int)v321) >= 0xFF) {
            } else {
                v177 = v321 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v254 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_238:
            v255 = NativeSupport.exceptionOccurred();
        } else {
            v255 = NativeSupport.raw(a1);
        }
        v258 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_257;
        }
        if ((NativeSupport.raw(a1, v255, NumberFormatException.class)) == 0) {
            // label LABEL_257:
            Throw(v255);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(5873, v314))) != 0) {
            // goto LABEL_242;
        }
        v273 = Object.lookup();
        v275 = new Class[3];
        v275[0] = MethodHandles.Lookup.class;
        v275[1] = String.class;
        v275[2] = MethodType.class;
        v282 = MethodType.methodType();
        v273.findStatic();
        v287 = new Class[3];
        v287[0] = Object.class;
        v287[1] = Long.TYPE;
        v287[2] = Long.TYPE;
        v296 = MethodType.methodType();
        v298 = new Object[3];
        v298[0] = v273;
        v298[1] = "\u00e7";
        v298[2] = v296;
        v314 = InternalUtil.invokeMethodHandle();
        v314 = InternalUtil.spreadOf();
        v304 = NewGlobalRef(v314);
        v314 = sub_46EF4360ED20(a1, 5873, v304);
        // label LABEL_242:
        v260 = new Object[3];
        v260[0] = v255;
        v265 = Long.valueOf();
        v260[1] = v265;
        v266 = Long.valueOf();
        v260[2] = v266;
        v270 = InternalUtil.invokeSpread();
        if (v270 == 0) {
            // goto LABEL_253;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef429ba550  ((La/Pg;)Ljava/util/List;)
    // lift confidence: low
    public static List B(Pg arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v27;
            long v32;
            long v33;
            long v37;
            long v46;
            long v48;
            long v54;
            long v59;
            long v68;
            long v70;
            long v71;
            long v76;
            long v78;
            long v83;
            long v84;
            long v88;
            long v91;
            long v93;
            long v100;
            long v104;
            long v113;
            long v115;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v133;
            long v135;
            long v142;
            long v146;
            long v155;
            long v157;
            long v161;
            long v163;
            long v168;
            long v169;
            long v173;
            int v176;
            long v182;
            long v184;
            long v191;
            long v196;
            long v202;
            long v205;
            long v207;
            long v213;
            long v215;
            long v217;
            long v223;
            long v228;
            long v231;
            long v239;
            long v241;
            long v242;
            long v247;
            long v252;
            long v253;
            long v256;
            long v258;
            long v263;
            long v264;
            long v268;
            long v271;
            long v273;
            long v280;
            long v285;
            long v294;
            long v296;
            long v302;
            long v313;
            long v314;
            long v315;
            long v319;
            long v321;
            long v322;

        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = xM.a ^ 0x4E6CAB0396E3;
        if (((int)(NativeSupport.raw(5876, v313))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v182 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v184 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v184[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v184[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v184[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v191 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v319 = v182.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v196 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v202 = GetStaticObjectField(Long.class);
            v196[0] = v202;
            v196[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v205 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v207 = new Object[3];
            v207[0] = v182;
            v207[1] = "\u00e7";
            v207[2] = v205;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v313 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v313 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v213 = NewGlobalRef(v313);
            v313 = sub_46EF4360ED20(a1, 5876, v213);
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
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v23 = new ArrayList();
        if (v23 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v23 == 0) {
            // goto LABEL_249;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(5877, v313))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v215 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v217 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v217[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v217[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v217[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v223 = MethodType.methodType();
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
            v215.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v228 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v231 = env;
            NativeSupport.raw(a1, v228, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v228[1] = Long.TYPE;
            v228[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v239 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v241 = new Object[3];
            v241[0] = v215;
            v242 = &aBxes[2];
            v241[1] = v242;
            v241[2] = v239;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v313 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v313 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v247 = NewGlobalRef(v313);
            v313 = sub_46EF4360ED20(a1, 5877, v247);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v27 = new Object[3];
        v27[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v32 = Long.valueOf();
        v27[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v33 = Long.valueOf();
        v27[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v37 = InternalUtil.invokeSpread();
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
        if (v37 == 0) {
            // label LABEL_249:
            // label LABEL_250:
            // goto LABEL_4;
        }
        v315 = v37.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v321 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_249;
            }
            v314 = (int)(v315.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v314) == 0) {
                // label LABEL_228:
                if (0 != 0) {
                    PopLocalFrame(v23);
                }
                return null;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_249;
            }
            v314 = v315.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Bd.class == 0) {
                // goto LABEL_4;
            }
            if ((v314 instanceof Bd) == 0) {
                // goto LABEL_250;
            }
            if (((int)(NativeSupport.raw(5879, v313))) == 0) {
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
                v48[0] = MethodHandles.Lookup.class;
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
                v54 = MethodType.methodType();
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
                v46.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v59 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v59[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v59[1] = Long.TYPE;
                v59[2] = Long.TYPE;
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
                v70[0] = v46;
                v71 = &aBxes[2];
                v70[1] = v71;
                v70[2] = v68;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v313 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v313 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(a1, 5879, v76);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v78 = new Object[3];
            v78[0] = v314;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v83 = Long.valueOf();
            v78[1] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v84 = Long.valueOf();
            v78[2] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v88 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.trim == 0) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_249;
            }
            v314 = v88.trim();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(5880, v313))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v91 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v93 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v93[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v93[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v93[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v100 = MethodType.methodType();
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
                v322 = v91.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v104 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v104[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v104[1] = Long.TYPE;
                v104[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v113 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v115 = new Object[3];
                v115[0] = v91;
                v115[1] = "\u00e7";
                v115[2] = v113;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v313 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v313 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v119 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(a1, 5880, v119);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Object[3];
            v121[0] = v314;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v126 = Long.valueOf();
            v121[1] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = Long.valueOf();
            v121[2] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v131 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(5881, v313))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v133 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v135 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v135[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v135[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v135[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v142 = MethodType.methodType();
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
                v322 = v133.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v146 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v146[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v146[1] = Long.TYPE;
                v146[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v155 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v157 = new Object[3];
                v157[0] = v133;
                v157[1] = "\u00e7";
                v157[2] = v155;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v313 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v313 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v161 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(a1, 5881, v161);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v163 = new Object[3];
            v163[0] = v131;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v168 = Long.valueOf();
            v163[1] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v169 = Long.valueOf();
            v163[2] = v169;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v173 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v20 != 0) {
                // goto LABEL_228;
            }
            if (List.class == 0) {
                // goto LABEL_234;
            }
            if (self.add == 0) {
                // goto LABEL_234;
            }
            if (v23 == 0) {
                break;
            }
            v314 = v23.add(v173);
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (((int)v321) >= 0xFF) {
            } else {
                v176 = v321 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v252 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_234:
            v253 = NativeSupport.exceptionOccurred();
        } else {
            v253 = NativeSupport.raw(a1);
        }
        v256 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        if ((NativeSupport.raw(a1, v253, NumberFormatException.class)) == 0) {
            // label LABEL_253:
            Throw(v253);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(5882, v313))) != 0) {
            // goto LABEL_238;
        }
        v271 = Object.lookup();
        v273 = new Class[3];
        v273[0] = MethodHandles.Lookup.class;
        v273[1] = String.class;
        v273[2] = MethodType.class;
        v280 = MethodType.methodType();
        v271.findStatic();
        v285 = new Class[3];
        v285[0] = Object.class;
        v285[1] = Long.TYPE;
        v285[2] = Long.TYPE;
        v294 = MethodType.methodType();
        v296 = new Object[3];
        v296[0] = v271;
        v296[1] = "\u00e7";
        v296[2] = v294;
        v313 = InternalUtil.invokeMethodHandle();
        v313 = InternalUtil.spreadOf();
        v302 = NewGlobalRef(v313);
        v313 = sub_46EF4360ED20(a1, 5882, v302);
        // label LABEL_238:
        v258 = new Object[3];
        v258[0] = v253;
        v263 = Long.valueOf();
        v258[1] = v263;
        v264 = Long.valueOf();
        v258[2] = v264;
        v268 = InternalUtil.invokeSpread();
        if (v268 == 0) {
            // goto LABEL_249;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public static LocalDate n(List arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef429bdf80  (([Ljava/lang/Object;)Ljava/time/LocalDate;)
    // lift confidence: low
    private static LocalDate j(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticIntMethodA x2, CallStaticObjectMethodA x33, ExceptionCheck x259, ExceptionClear x36, ExceptionOccurred x78, GetArrayLength x29, GetObjectArrayElement x10, GetPrimitiveArrayCritical x16, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x41, NewGlobalRef x19, NewIntArray x1, NewObjectArray x81, NewStringUTF x38, PopLocalFrame x2, ReleasePrimitiveArrayCrit
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef429cd110  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int S(Object[] arg0) {
            byte v10;
            byte v15;
            int v19;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v37;
            long v41;
            long v45;
            long v49;
            long v53;
            long v56;
            long v61;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v85;
            long v87;
            long v94;
            long v96;
            long v102;
            long v105;
            long v110;
            long v112;
            long v114;
            long v120;
            long v123;
            long v125;
            long v131;
            long v132;
            long v136;
            long v137;
            long v142;
            long v144;
            long v151;
            long v156;
            long v159;
            long v167;
            long v169;
            long v175;
            long v182;
            long v183;

        if (arg0 == 0) {
            // goto LABEL_127;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_128;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_54;
        }
        if (arg0[1] == 0) {
            // label LABEL_127:
            // label LABEL_128:
            return 0;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof Integer;
        if (v15 == 0) {
            // label LABEL_54:
            // label LABEL_55:
            // goto LABEL_128;
        }
        if (arg0[0] == 0) {
            // goto LABEL_127;
        }
        arg0[0].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_55;
        }
        if (arg0[2] == 0) {
            // goto LABEL_127;
        }
        v19 = arg0[2].intValue();
        if (((int)(NativeSupport.raw(5883, v182))) == 0) {
            v183 = Object.lookup();
            return 0;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v61 = MethodType.methodType();
            v183 = v183.findStatic();
            return 0;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v183;
            v76[1] = "\u00e7";
            v76[2] = v74;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 5883, v82);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(5885, v182))) != 0) {
            // goto LABEL_37;
        }
        // label LABEL_86:
        v85 = NativeSupport.exceptionOccurred();
        // goto LABEL_113;
        v36 = env;
        v87 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
        v36 = env;
        NativeSupport.raw(a1, v87, 1, String.class);
        v36 = env;
        NativeSupport.raw(a1, v87, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_86;
        }
        v94 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        // goto LABEL_86;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_86;
        }
        v96 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v84.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (Integer.class == 0) {
                // goto LABEL_86;
            }
            v102 = env;
            v183 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_112;
            }
            v105 = NativeSupport.raw(a1, 2, Class.class, 0);
            v105[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v102 = env;
            v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v105[1] = v110;
            if (MethodType.class == 0) {
                // goto LABEL_86;
            }
            v112 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v36 = env;
            v114 = NativeSupport.raw(a1, 3, Object.class, 0, v105, v94);
            v114[0] = v84;
            v114[1] = aBxes;
            v114[2] = v112;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 5885, v120);
            // label LABEL_37:
            v36 = env;
            v37 = NativeSupport.raw(a1, 2, Object.class, 0, v24);
            v41 = Integer.valueOf();
            v37[0] = v41;
            v45 = Long.valueOf();
            v37[1] = v45;
            v49 = InternalUtil.invokeSpread();
            v49.intValue();
            return 0;
            // goto LABEL_86;
            // goto LABEL_112;
            // goto LABEL_86;
            // goto LABEL_112;
            v85 = NativeSupport.raw(a1);
        } else {
            v85 = NativeSupport.raw(a1);
        }
        // label LABEL_113:
        v123 = env;
        if (NumberFormatException.class != 0) {
            if ((NativeSupport.raw(a1, v85, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(5886, v182))) == 0) {
                    v142 = Object.lookup();
                    return 0;
                    v144 = new Class[3];
                    v144[0] = MethodHandles.Lookup.class;
                    v144[1] = String.class;
                    v144[2] = MethodType.class;
                    v151 = MethodType.methodType();
                    return 0;
                    v142.findStatic();
                    return 0;
                    v156 = new Class[3];
                    v159 = env;
                    NativeSupport.raw(a1, v156, 0, Object.class);
                    v156[1] = Long.TYPE;
                    v156[2] = Long.TYPE;
                    v167 = MethodType.methodType();
                    v169 = new Object[3];
                    v169[0] = v142;
                    v169[1] = "\u00e7";
                    v169[2] = v167;
                    v182 = InternalUtil.invokeMethodHandle();
                    v182 = InternalUtil.spreadOf();
                    v175 = NewGlobalRef(v182);
                    v182 = sub_46EF4360ED20(a1, 5886, v175);
                }
                v125 = new Object[3];
                v125[0] = v85;
                v131 = Long.valueOf();
                v125[1] = v131;
                v132 = Long.valueOf();
                v125[2] = v132;
                v136 = InternalUtil.invokeSpread();
                if (v136 != 0) {
                    v137 = env;
                    // label LABEL_133:
                    NativeSupport.raw(a1, v136);
                    return 0;
                }
                // goto LABEL_127;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v137 = env;
        // goto LABEL_133;
        // label LABEL_112:
        v85 = NativeSupport.raw(a1);
        // goto LABEL_113;
    }

    // native EA: 0x46ef429cefc0  (([Ljava/lang/Object;)Ljava/time/LocalDate;)
    // lift confidence: low
    private static LocalDate h(Object[] arg0) {
            byte v10;
            long v13;
            byte v16;
            int v19;
            int v21;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            int v39;
            long v46;
            long v49;
            long v54;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v78;
            byte v79;
            long v87;
            long v89;
            long v92;
            long v96;
            long v98;
            long v100;
            long v101;
            long v102;
            long v103;

        v102 = 4;
        if (arg0 == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_44;
        }
        v10 = arg0[4] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_47;
        }
        if (arg0[4] == 0) {
            // goto LABEL_43;
        }
        v13 = arg0[4].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof Integer;
        if (v16 == 0) {
            // label LABEL_47:
            // label LABEL_48:
            // label LABEL_44:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v19 = arg0[0].intValue();
        v102 = 3;
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // goto LABEL_48;
        }
        if (arg0[3] == 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        v21 = arg0[3].intValue();
        v26 = v13 ^ xM.a;
        if (((int)(NativeSupport.raw(5888, v96))) == 0) {
            v98 = Object.lookup();
            return null;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v98 = v98.findStatic();
            return null;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v98;
            v69[1] = "\u00e7";
            v69[2] = v67;
            v96 = InternalUtil.invokeMethodHandle();
            v96 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(a1, 5888, v75);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v100 = v21;
        if (v38 == 0) {
            if (v21 != 2) {
                if (v26 <= 0) {
                    v39 = -(v26 != 0);
                }
                v102 = v39;
                if (v26 < 0) {
                    // goto LABEL_77;
                }
                v101 = 4;
                if (v21 != 4) {
                    return null;
                }
            }
            v100 = v19;
        }
        v102 = 1;
        if (arg0.length <= 1) {
            // label LABEL_42:
            // goto LABEL_96;
        }
        // label LABEL_77:
        v78 = env;
        if (Integer.class == 0) {
            // label LABEL_99:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        v79 = NativeSupport.raw(a1, arg0[1], Integer.class);
        if (v79 != 0) {
            if (Integer.class == 0) {
                // goto LABEL_98;
            }
            if (self.intValue == 0) {
                // goto LABEL_98;
            }
            if (arg0[1] == 0) {
                // label LABEL_95:
                // label LABEL_96:
                v78 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_98;
                // goto LABEL_99;
            }
            v101 = arg0[1].intValue();
            if (NativeSupport.hasException()) {
                // label LABEL_98:
                v89 = NativeSupport.exceptionOccurred();
                // goto LABEL_100;
            }
            v103 = 2;
            if (arg0.length <= 2) {
                // goto LABEL_42;
            }
            if ((arg0[2] instanceof Integer) != 0) {
                if (arg0[2] != 0) {
                    v102 = arg0[2].intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_98;
                    }
                    if (LocalDate.class == 0) {
                        // goto LABEL_98;
                    }
                    if (LocalDate.class == 0) {
                        // goto LABEL_98;
                    }
                    v87 = env;
                    v100 = NativeSupport.raw(a1, LocalDate.class, LocalDate.of, v100);
                    return null;
                    // goto LABEL_98;
                    v89 = NativeSupport.raw(a1);
                    // label LABEL_100:
                    v92 = env;
                    if (DateTimeException.class != 0) {
                        if ((NativeSupport.raw(a1, v89, DateTimeException.class)) != 0) {
                            return null;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v89);
                    return null;
                }
                // goto LABEL_95;
            }
        }
        // goto LABEL_96;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef429cff90  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef429cffa0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef429d0730  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x194A;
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
        if (xM.class == 0) {
            // goto LABEL_186;
        }
        if (xM.c == 0) {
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
        if (xM.c == 0) {
            // goto LABEL_183;
        }
        v129 = xM.c.get(v9);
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
        if (xM.class == 0) {
            // goto LABEL_23;
        }
        if (xM.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (xM.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, xM.class, xM.d);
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
        if (((int)(NativeSupport.raw(5906, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 5906, v84);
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
        if (((int)(NativeSupport.raw(5908, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 5908, v108);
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
                    v129 = NativeSupport.raw(a1, xM.class, xM.d);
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
                                    if (xM.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= xM.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(5913, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 5913, v112);
                                    }
                                    if (xM.b[0] == 0) {
                                        break;
                                    }
                                    v129 = xM.b[0].getBytes(v106);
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
                                    v129 = xM.a(v129);
                                    if (xM.c == 0) {
                                        break;
                                    }
                                    v129 = xM.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(5911, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x4D0078002F0061);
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
                v30 = sub_46EF4360ED20(a1, 5911, v58);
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

    // native EA: 0x46ef429d2430  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef429d2500  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = xM.a(v67);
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

    // native EA: 0x46ef429d3040  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xM.class == 0) {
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
        if (xM.class == 0) {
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
        if (((int)(NativeSupport.raw(5918, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 5918, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(5919, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 5919, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(5920, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 5920, v82);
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
            super.<init>(v89, xM.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef429d41f0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x154E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xM.f == 0) {
            // goto LABEL_206;
        }
        v158 = xM.f.get(v9);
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
        if (xM.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xM.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xM.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xM.e, v40, 2);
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
        if (xM.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xM.g.get(v158);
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
            if (((int)(NativeSupport.raw(5923, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 5923, v119);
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
            if (((int)(NativeSupport.raw(5924, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 5924, v125);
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
                        if (((int)(NativeSupport.raw(5930, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4D0078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 5930, v155);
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
            if (xM.class == 0) {
                // goto LABEL_185;
            }
            if (xM.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xM.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xM.class, xM.g);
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
        if (xM.f == 0) {
            // goto LABEL_206;
        }
        v158 = xM.f.putIfAbsent(v9);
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

    // native EA: 0x46ef429d64d0  ((IJIIJ)I)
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

    // native EA: 0x46ef429d65a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xM.b(v73);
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

    // native EA: 0x46ef429d71a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xM.class == 0) {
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
        if (((int)(NativeSupport.raw(5926, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 5926, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(5927, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 5927, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(5928, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 5928, v86);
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

    // native EA: 0x46ef429d8410  ((JJ)I)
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
        if (xM.class == 0) {
            // goto LABEL_138;
        }
        if (xM.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xM.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xM.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xM.i[0] != 0) {
            // goto LABEL_7;
        }
        if (xM.class == 0) {
            // goto LABEL_138;
        }
        if (xM.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xM.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xM.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xM.h[0] != 0) && ((xM.h[0] instanceof String) != 0)) {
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
                    v62 = ((-38) + ((v5 >> 35) & 0x7F)) + ((((-38) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = xM.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xM.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xM.h[0].toCharArray();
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
                        if (xM.class == 0) {
                            break;
                        }
                        if (xM.i == 0) {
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
                        if (xM.i == 0) {
                            // goto LABEL_135;
                        }
                        xM.i[(int)v6] = v50;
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

    // native EA: 0x46ef429d92d0  (()V)
    // lift confidence: low
    private static void a() {
            long v21;
            long v23;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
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
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            Object[] v112 = new Object[3];
            Object[] v114 = new Object[8];
            Object[] v117 = new Object[8];
            Object[] v120 = new Object[4];
            Object[] v121 = new Object[4];
            Object[] v122 = new Object[6];
            Object[] v124 = new Object[8];
            Object[] v126 = new Object[6];
            Object[] v127 = new Object[6];
            Object[] v128 = new Object[9];

        if (((int)(NativeSupport.raw(5932, v86))) != 0) {
            if (xM.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v21 = NativeSupport.newString(&0x11003300620043);
            v86 = v21.intern();
            v23 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 5932, v23);
            if (xM.h != 0) {
                // label LABEL_7:
                xM.h[0] = v86;
                if (((int)(NativeSupport.raw(5933, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v85 = v25.intern();
                    v27 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 5933, v27);
                }
                xM.h[1] = v85;
                if (((int)(NativeSupport.raw(5935, v84))) != 0) {
                } else {
                    __rdtsc();
                    v28 = NativeSupport.newString(&393243);
                    v84 = v28.intern();
                    v30 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 5935, v30);
                }
                xM.h[2] = v84;
                if (((int)(NativeSupport.raw(5936, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(&0x7F007F00590044);
                    v83 = v31.intern();
                    v33 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 5936, v33);
                }
                xM.h[3] = v83;
                if (((int)(NativeSupport.raw(5937, v82))) != 0) {
                } else {
                    __rdtsc();
                    v34 = NativeSupport.newString(&0x3F0004000A0013);
                    v82 = v34.intern();
                    v36 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 5937, v36);
                }
                xM.h[4] = v82;
                if (((int)(NativeSupport.raw(5938, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(stack);
                    v81 = v37.intern();
                    v39 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 5938, v39);
                }
                xM.h[5] = v81;
                if (((int)(NativeSupport.raw(5939, v80))) != 0) {
                } else {
                    __rdtsc();
                    v40 = NativeSupport.newString(&0x250012001B001D);
                    v80 = v40.intern();
                    v42 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 5939, v42);
                }
                xM.h[6] = v80;
                if (((int)(NativeSupport.raw(5940, v79))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v79 = v43.intern();
                    v45 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 5940, v45);
                }
                xM.h[7] = v79;
                if (((int)(NativeSupport.raw(5941, v78))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x34006D0063000D);
                    v78 = v46.intern();
                    v48 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 5941, v48);
                }
                xM.h[8] = v78;
                if (((int)(NativeSupport.raw(5944, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v77 = v49.intern();
                    v51 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 5944, v51);
                }
                xM.h[9] = v77;
                if (((int)(NativeSupport.raw(5945, v76))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v76 = v52.intern();
                    v54 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 5945, v54);
                }
                xM.h[10] = v76;
                if (((int)(NativeSupport.raw(5947, v75))) != 0) {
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
                    v55 = NativeSupport.newString(stack);
                    v75 = v55.intern();
                    v57 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 5947, v57);
                }
                xM.h[11] = v75;
                if (((int)(NativeSupport.raw(5948, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v74 = v58.intern();
                    v60 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 5948, v60);
                }
                xM.h[12] = v74;
                if (((int)(NativeSupport.raw(5949, v73))) != 0) {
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
                    v61 = NativeSupport.newString(stack);
                    v73 = v61.intern();
                    v63 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 5949, v63);
                }
                xM.h[13] = v73;
                if (((int)(NativeSupport.raw(5950, v72))) != 0) {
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
                    v64 = NativeSupport.newString(stack);
                    v72 = v64.intern();
                    v66 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 5950, v66);
                }
                xM.h[14] = v72;
                if (((int)(NativeSupport.raw(5951, v71))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v71 = v67.intern();
                    v69 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 5951, v69);
                }
                xM.h[15] = v71;
                return;
            }
        }
    }

    // native EA: 0x46ef429dabc0  ((JJ)Ljava/lang/Class;)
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

        v53 = xM.a(arg0);
        v54 = v53;
        if (xM.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xM.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xM.h[0] == 0) || (v15 = xM.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xM.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xM.class == 0) {
            // goto LABEL_41;
        }
        if (xM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xM.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xM.class, xM.i);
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
        if (xM.class == 0) {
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
        if (xM.class == 0) {
            // goto LABEL_41;
        }
        if (xM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xM.class, xM.h);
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

    // native EA: 0x46ef429db3a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef429db820  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        v30 = xM.a(arg0);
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
                if (xM.class == 0) {
                    // goto LABEL_4;
                }
                if (xM.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xM.b(v30);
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

    // native EA: 0x46ef429dbc00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        v150 = xM.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xM.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xM.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xM.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xM.h[0] != 0) {
            v16 = xM.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xM.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xM.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xM.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xM.i[0] != 0) {
                        v150 = xM.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xM.i[0] != 0) {
                            v150 = xM.i[0].substring(v151);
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
                            if (xM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xM.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xM.b(v150);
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
                            if (xM.i[0] != 0) {
                                v150 = xM.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xM.i[0] != 0) {
                                    v150 = xM.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xM.i[0] != 0) {
                                        v150 = xM.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xM.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xM.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xM.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xM.h == 0) {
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
                                                if (xM.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xM.h[(int)v151] = v124;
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
                                                        if (xM.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xM.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xM.b(v150);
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
                                            if (xM.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xM.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(5952, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 5952, v94);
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
                                                if (((int)(NativeSupport.raw(5953, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 5953, v148);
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
                                            if (xM.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xM.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xM.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xM.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xM.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xM.b(&0x26D6F1A87ECB6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xM.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xM.class == 0) {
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
        v108 = xM.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xM.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xM.h[0].getKey();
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

    // native EA: 0x46ef429ddbe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef429de360  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        v37 = xM.a(arg0);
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
                if (xM.class == 0) {
                    // goto LABEL_4;
                }
                if (xM.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xM.b(v37);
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

    // native EA: 0x46ef429de7c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        v315 = xM.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xM.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xM.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xM.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xM.h[0] == 0) || (v16 = xM.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xM.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xM.h[0] != 0) {
                v315 = xM.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.b == 0) {
            // goto LABEL_4;
        }
        v315 = xM.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (xM.class == 0) {
                    // goto LABEL_4;
                }
                if (xM.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xM.b(v315);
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
        if (xM.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xM.a == 0) {
                // goto LABEL_4;
            }
            v315 = xM.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(5954, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 5954, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = xM.b(&0x26D6F1A87ECB6);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (xM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xM.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xM.b(v315);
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
                        if (xM.h == 0) {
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
                        if (xM.h == 0) {
                            // goto LABEL_289;
                        }
                        xM.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(5955, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 5955, v172);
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
                        if (((int)(NativeSupport.raw(5956, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 5956, v197);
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
                        if (xM.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xM.h[0].getName();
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
                        if (xM.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xM.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(5960, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 5960, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (xM.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xM.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xM.b(&0x26D6F1A87ECB6);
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
            if (xM.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef429e1ce0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 219)) > 0x23) || (, !(_bittest64(&0x900000001, (int)(v139 + 37))))) {
            if (((int)v139) != 87) {
                if (xM.class == 0) {
                    // goto LABEL_19;
                }
                if (xM.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (xM.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, xM.class, xM.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (xM.h == 0) {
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
                v139 = NativeSupport.raw(a1, xM.class, xM.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (xM.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, xM.class, xM.a, arg4);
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
                                    if (v139 == 231) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 101) {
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
        if (xM.class == 0) {
            // goto LABEL_19;
        }
        if (xM.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, xM.class, xM.c, arg4);
        v20 = env;
        if (xM.h == 0) {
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
        v139 = NativeSupport.raw(a1, xM.class, xM.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (xM.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, xM.class, xM.a, arg4);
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
                            case 87:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 254:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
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
        if (((int)(NativeSupport.raw(5961, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 5961, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(5962, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 5962, v111);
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
        if (((int)(NativeSupport.raw(5963, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 5963, v114);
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

    // native EA: 0x46ef429e3af0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xM.a(arg0);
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

    // native EA: 0x46ef429e4170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (xM.class == 0) {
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
        if (xM.class == 0) {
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
        if (((int)(NativeSupport.raw(5957, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 5957, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(5958, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 5958, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(5959, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 5959, v79);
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
            super.<init>(v86, xM.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef429e5320  (()V)
    // lift confidence: low
    private static void _beb039a2af356d781b8cbbc2a5c27c80() {
            long v14;
            long v25;
            long v30;
            long v35;
            long v39;
            long v43;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v56;
            int v57;
            long v64;
            long v71;
            long v72;
            long v74;
            int v78;
            int v80;
            long v81;
            long v84;
            long v85;
            long v87;
            int v100;
            int v106;
            long v114;
            long v121;
            long v126;
            long v127;
            long v129;
            long v134;
            long v135;
            long v137;
            long v141;
            long v144;
            int v145;
            int v146;
            long v153;
            int v154;
            long v164;
            long v169;
            long v171;
            long v172;
            long v174;
            int v181;
            long v184;
            long v185;
            long v187;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            int v211;
            int v213;
            long v215;
            int v216;
            long v218;
            int v219;
            long v221;
            int v222;
            long v224;
            int v225;
            int v227;
            int v231;
            long v232;
            int v233;
            long v234;
            int v235;
            long v236;
            int v237;
            long v238;
            int v239;
            long v240;
            int v241;
            long v242;
            int v243;
            long v244;
            int v245;
            long v246;
            int v256;
            int v264;
            int v265;
            long v274;
            long v280;
            long v282;
            long v289;
            long v294;
            long v304;
            long v306;
            long v312;
            long v314;
            long v318;
            long v322;
            long v326;
            long v336;
            long v337;
            long v338;
            long v339;
            long v343;
            long v345;
            long v358;
            long v359;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            int v421;
            int v424;
            Object[] v425 = new Object[2];
            Object[] v427 = new Object[2];
            Object[] v429 = new Object[4];
            Object[] v431 = new Object[4];
            Object[] v432 = new Object[6];
            Object[] v433 = new Object[20];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v336 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v336 == 0) {
            // goto LABEL_348;
        }
        v336 = v336.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Mi == 0) {
            // goto LABEL_4;
        }
        v336 = odd.Mi(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        xM.a = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = xM.a ^ 0x3E2AC23090A0;
        v336 = (int)(((xM.a ^ 0x3E2AC23090A0) >> 32) >>> 32);
        v336 = 16;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (xM.h == 0) {
            // goto LABEL_4;
        }
        xM.h = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 16;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (xM.i == 0) {
            // goto LABEL_4;
        }
        xM.i = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xM.a == 0) {
            // goto LABEL_4;
        }
        xM.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v338.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_348;
        }
        super.<init>(v338);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xM.class == 0) {
            // goto LABEL_4;
        }
        if (xM.d == 0) {
            // goto LABEL_4;
        }
        xM.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(5964, v372))) != 0) {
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
            v372 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v372);
            v30 = sub_46EF4360ED20(env, 5964, v49);
        }
        v336 = Cipher.getInstance(v30);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(5965, v371))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v371);
            v35 = sub_46EF4360ED20(env, 5965, v52);
        }
        v338.m256i_i64[0] = v35;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v39 = new byte[8];
        v338.m256i_i64[1] = v39;
        if (v39 != 0) {
            v338.m256i_i64[2] = v39;
            v338.m256i_i32[6] = 0;
            v345 = HIBYTE(xM.a);
            v361 = SHIBYTE(xM.a);
            v339 = (int)(SHIBYTE(xM.a));
            if ((v338.m256i_i32[6] >= v39.length) || (v338.m256i_i32[6] < 0)) {
                // label LABEL_289:
                // goto LABEL_349;
            }
            NativeSupport.setByteArrayRegion(v39, v338.m256i_u32[6], 1, v339);
            while (1) {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v338.m256i_i32[6] = 1;
                v56 = ((long)(v14 << 8)) >> 56;
                v339 = (int)(((int)(v56 >>> 32)) >>> 32);
                v339 = (byte)v56;
                if (v338.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v57) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_289;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v424 = *v338.m256i_i8;
                    *v338.m256i_i8 = v424;
                }
                v338.m256i_i32[4] = ++v44;
                v338.m256i_i32[6] = 8;
                v43 = 8 + 8;
                if (8 == 56) {
                    v338.m256i_i64[2] = new DESKeySpec();
                    if (v338.m256i_i64[2] != 0) {
                        *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
                        v338.m256i_i64[1] = v338.m256i_i64[3];
                        v338.m256i_i64[2] = v338.m256i_i64[3];
                        v338.m256i_i64[3] = v338.m256i_i64[2];
                        if (v338.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v338.m256i_u64[3]);
                        if (v338.m256i_i64[0] == 0) {
                            break;
                        }
                        v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v338.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v338.m256i_i64[2] = v64;
                            v338.m256i_i32[6] = 8;
                            v338.m256i_i64[3] = new byte[8];
                            if (v338.m256i_i64[3] != 0) {
                                if (v338.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v338.m256i_u64[3]);
                                if (v336 == 0) {
                                    break;
                                }
                                v336.init(v337);
                                v336 = 2;
                                v336 = new String[(int)v336];
                                if (v336 != 0) {
                                    v336 = 0;
                                    if (((int)(NativeSupport.raw(5966, v370))) != 0) {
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
                                        v72 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v370 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v370);
                                        v71 = sub_46EF4360ED20(env, 5966, v74);
                                    }
                                    v336 = sub_46EF4360F510(env, v71);
                                    v363 = v336;
                                    while (1) {
                                        v343 = 0;
                                        v359 = 0;
                                        v80 = (-1) + 1;
                                        v337 = (-1) + 1;
                                        v81 = (int)(((int)(v337 >>> 32)) >>> 32);
                                        v338.m256i_i32[2] = 16;
                                        v362 = 16;
                                        v81 = (16 + (-1)) + 1;
                                        v338.m256i_i64[0] = v81;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_348;
                                        }
                                        v336 = v71.substring(v337);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v337 = -1;
                                        if (((int)(NativeSupport.raw(5967, v369))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v85 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v369 = v85.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v87 = NewGlobalRef(v369);
                                            v84 = sub_46EF4360ED20(env, 5967, v87);
                                        }
                                        v338.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v336 == 0) {
                                            // goto LABEL_348;
                                        }
                                        v337 = v336.getBytes(v338);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v338.m256i_i64[0] = v337;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v336 == 0) {
                                            // goto LABEL_348;
                                        }
                                        v337 = v336.doFinal(v338);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (xM.class == 0) {
                                            break;
                                        }
                                        if (xM.a == 0) {
                                            break;
                                        }
                                        v337 = xM.a(v337);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v337 == 0) {
                                            // goto LABEL_348;
                                        }
                                        v337 = v337.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v343) < 0xFF) {
                                            v100 = v343 + 1;
        }
                                        v343 = 0;
                                        v338.m256i_i32[0] = v359;
                                        v338.m256i_i64[0] = v337;
                                        if (v336 == 0) {
                                            // goto LABEL_348;
                                        }
                                        v336[(int)v359] = v337;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v336 = v362 + v80;
                                        v337 = __PAIR64__((int)(v336 >>> 32), v363);
                                        if ((((int)v362) + v80) >= ((int)v363)) {
                                            if (xM.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xM.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            xM.b = v336;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v114 = new ConcurrentHashMap();
                                            if (v114 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v114 == 0) {
                                                // goto LABEL_348;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (xM.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xM.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            xM.c = v114;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v121 = new HashMap();
                                            if (v121 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v338.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v121 == 0) {
                                                // goto LABEL_348;
                                            }
                                            super.<init>(v338);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (xM.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xM.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            xM.g = v121;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(5968, v368))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v368 = v127.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v129 = NewGlobalRef(v368);
                                                v126 = sub_46EF4360ED20(env, 5968, v129);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v336 = Cipher.getInstance(v126);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v337 = (int)(((int)(v336 >>> 32)) >>> 32);
                                            v337 = 2;
                                            if (((int)(NativeSupport.raw(5969, v367))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v367 = v135.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v137 = NewGlobalRef(v367);
                                                v134 = sub_46EF4360ED20(env, 5969, v137);
                                            }
                                            v338.m256i_i64[0] = v134;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v338.m256i_i32[2] = 8;
                                            v141 = new byte[8];
                                            v338.m256i_i64[1] = v141;
                                            if (v141 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v338.m256i_i64[2] = v141;
                                            v338.m256i_i32[6] = 0;
                                            v339 = __PAIR64__((int)(v345 >>> 32), v361);
                                            if ((v338.m256i_i32[6] >= v141.length) || (v338.m256i_i32[6] < 0)) {
                                                // goto LABEL_289;
                                            }
                                            NativeSupport.setByteArrayRegion(v141, v338.m256i_u32[6], 1, v339);
                                            while (1) {
                                                v338.m256i_i64[2] = v338.m256i_i64[1];
                                                v343 = 1;
                                                v338.m256i_i32[6] = 1;
                                                v153 = ((long)(v14 << 8)) >> 56;
                                                v339 = (int)(((int)(v153 >>> 32)) >>> 32);
                                                v339 = (byte)v153;
                                                if (v338.m256i_i64[1] == 0) {
                                                    // goto LABEL_348;
                                                }
                                                v154 = v338.m256i_i64[1].length;
                                                if ((v338.m256i_i32[6] >= v154) || (v338.m256i_i32[6] < 0)) {
                                                    // goto LABEL_289;
                                                }
                                                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                if (v343 >= 0xFF) {
                                                    v421 = *v338.m256i_i8;
                                                    *v338.m256i_i8 = v421;
                                                } else {
                                                    ++v146;
                                                }
                                                v145 = v343 + 1;
                                                v338.m256i_i32[4] = v343 + 1;
                                                v338.m256i_i32[6] = 8;
                                                v144 = 8 + 8;
                                                v343 = 0;
                                                if (v144 == 64) {
                                                    v338.m256i_i64[2] = new DESKeySpec();
                                                    if (v338.m256i_i64[2] != 0) {
                                                        *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
                                                        v338.m256i_i64[1] = v338.m256i_i64[3];
                                                        v338.m256i_i64[2] = v338.m256i_i64[3];
                                                        v338.m256i_i64[3] = v338.m256i_i64[2];
                                                        if (v338.m256i_i64[2] == 0) {
                                                            // goto LABEL_348;
                                                        }
                                                        super.<init>(v338.m256i_u64[3]);
                                                        if (v338.m256i_i64[0] == 0) {
                                                            // goto LABEL_348;
                                                        }
                                                        v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
                                                        v164 = new IvParameterSpec();
                                                        v338.m256i_i64[1] = v164;
                                                        if (v164 != 0) {
                                                            v338.m256i_i64[2] = v164;
                                                            v338.m256i_i32[6] = 8;
                                                            v338.m256i_i64[3] = new byte[8];
                                                            if (v338.m256i_i64[3] != 0) {
                                                                if (v338.m256i_i64[2] == 0) {
                                                                    // goto LABEL_348;
                                                                }
                                                                super.<init>(v338.m256i_u64[3]);
                                                                if (v336 == 0) {
                                                                    // goto LABEL_348;
                                                                }
                                                                v336.init(v337);
                                                                v336 = 2;
                                                                v169 = new long[2];
                                                                if (v169 != 0) {
                                                                    v336 = 0;
                                                                    if (((int)(NativeSupport.raw(5971, v366))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v172 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v366 = v172.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v174 = NewGlobalRef(v366);
                                                                        v171 = sub_46EF4360ED20(env, 5971, v174);
                                                                    }
                                                                    v336 = sub_46EF4360F510(env, v171);
                                                                    v337 = 0;
                                                                    v338.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v361 = 0;
                                                                        v358 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v171 == 0) {
                                                                            // goto LABEL_348;
                                                                        }
                                                                        v336 = v171.substring(v337);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(5972, v365))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v185 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v365 = v185.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v187 = NewGlobalRef(v365);
                                                                            v184 = sub_46EF4360ED20(env, 5972, v187);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v336 == 0) {
                                                                            // goto LABEL_348;
                                                                        }
                                                                        v336 = v336.getBytes(v184);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v337 = v361;
                                                                        v338.m256i_i64[0] = v336;
                                                                        v338.m256i_i32[2] = 0;
                                                                        if (v336 == 0) {
                                                                            // goto LABEL_348;
                                                                        }
                                                                        if (v338.m256i_i32[2] >= v336.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[2] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v191 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[0] = *(v191 + v338.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v336, v191, 2);
                                                                        v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                                                                        v338.m256i_i64[1] = v336;
                                                                        v338.m256i_i32[4] = 1;
                                                                        if (v338.m256i_i32[4] >= v336.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v193 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[2] = *(v193 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v336, v193, 2);
                                                                        v338.m256i_i64[2] = 2;
                                                                        v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                                                                        v338.m256i_i64[1] = v336;
                                                                        if (v338.m256i_i32[4] >= v336.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v195 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[2] = *(v195 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v336, v195, 2);
                                                                        v338.m256i_i64[2] = 3;
                                                                        v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                                                        v338.m256i_i64[1] = v336;
                                                                        if (v338.m256i_i32[4] >= v336.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v197 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[2] = *(v197 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v336, v197, 2);
                                                                        v338.m256i_i64[2] = 4;
                                                                        v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                                                        v338.m256i_i64[1] = v336;
                                                                        if (v338.m256i_i32[4] >= v336.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v199 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[2] = *(v199 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v336, v199, 2);
                                                                        v338.m256i_i64[2] = 5;
                                                                        v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                                                        v338.m256i_i64[1] = v336;
                                                                        if (v338.m256i_i32[4] >= v336.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v201 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[2] = *(v201 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v336, v201, 2);
                                                                        v338.m256i_i64[2] = 6;
                                                                        v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                                                        v338.m256i_i64[1] = v336;
                                                                        if (v338.m256i_i32[4] >= v336.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v203 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[2] = *(v203 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v336, v203, 2);
                                                                        v338.m256i_i64[2] = 7;
                                                                        v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                                        v338.m256i_i64[1] = v336;
                                                                        if ((v338.m256i_i32[4] >= v336.length) || (v338.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v205 = GetPrimitiveArrayCritical(v336, 0);
                                                                        v338.m256i_i32[2] = *(v205 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v336, v205, 2);
                                                                        v338.m256i_i64[0] = v338.m256i_u8[8];
                                                                        v338.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                                        v338.m256i_i64[0] = v338.m256i_i64[2];
                                                                        v338.m256i_i32[2] = 8;
                                                                        v207 = new byte[8];
                                                                        v338.m256i_i64[1] = v207;
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v338.m256i_i64[2] = v207;
                                                                        v338.m256i_i32[6] = 0;
                                                                        v339 = (int)(SHIBYTE(v338.m256i_u64[1]));
                                                                        if (v338.m256i_i32[6] >= v207.length) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v207, v338.m256i_u32[6], 1, v339);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 1;
                                                                        v339 = (int)(SBYTE6(v338.m256i_u64[1]));
                                                                        v211 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v211) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 2;
                                                                        v339 = (int)(SBYTE5(v338.m256i_u64[1]));
                                                                        v213 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v213) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 3;
                                                                        v215 = (int)(v338.m256i_u64[1] >>> 32);
                                                                        v215 = SBYTE4(v338.m256i_u64[1]);
                                                                        v216 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v216) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v215);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 4;
                                                                        v218 = v338.m256i_u64[1] >> 24;
                                                                        v218 = SBYTE3(v338.m256i_u64[1]);
                                                                        v219 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v219) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v218);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 5;
                                                                        v221 = v338.m256i_u64[1] >> 16;
                                                                        v221 = SBYTE2(v338.m256i_u64[1]);
                                                                        v222 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v222) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v221);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 6;
                                                                        v224 = v338.m256i_u64[1] >> 8;
                                                                        v224 = SBYTE1(v338.m256i_u64[1]);
                                                                        v225 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v225) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v224);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 7;
                                                                        v339 = (int)(((int)(v338.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v339 = (byte)v338.m256i_u64[1];
                                                                        v227 = v338.m256i_i64[1].length;
                                                                        if ((v338.m256i_i32[6] >= v227) || (v338.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                                        v338.m256i_i64[1] = v336;
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v338.m256i_i64[1] == 0) {
                                                                            // goto LABEL_348;
                                                                        }
                                                                        v338.m256i_i64[1] = v338.m256i_i64[1].doFinal(v338.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v338.m256i_i32[4] = 0;
                                                                        if (v338.m256i_i64[1] == 0) {
                                                                            // goto LABEL_348;
                                                                        }
                                                                        v231 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[4] >= v231) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[4] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v232 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[2] = *(v232 + v338.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v232, 2);
                                                                        v338.m256i_i64[1] = ((long)v338.m256i_u32[2]) << 56;
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v338.m256i_i32[6] = 1;
                                                                        v233 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v233) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v234 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[4] = *(v234 + v338.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v234, 2);
                                                                        v338.m256i_i64[3] = 2;
                                                                        v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 48;
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v235 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v235) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v236 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[4] = *(v236 + v338.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v236, 2);
                                                                        v338.m256i_i64[3] = 3;
                                                                        v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 40;
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v237 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v237) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v238 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[4] = *(v238 + v338.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v238, 2);
                                                                        v338.m256i_i64[3] = 4;
                                                                        v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 32;
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v239 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v239) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v240 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[4] = *(v240 + v338.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v240, 2);
                                                                        v338.m256i_i64[3] = 5;
                                                                        v338.m256i_i64[1] = (int)(v338.m256i_i32[4] << 24);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v241 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v241) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v242 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[4] = *(v242 + v338.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v242, 2);
                                                                        v338.m256i_i64[3] = 6;
                                                                        v338.m256i_i64[1] = v338.m256i_u8[16] << 16;
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v243 = v338.m256i_i64[1].length;
                                                                        if (v338.m256i_i32[6] >= v243) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        if (v338.m256i_i32[6] < 0) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v244 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[4] = *(v244 + v338.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v244, 2);
                                                                        v338.m256i_i64[3] = 7;
                                                                        v338.m256i_i64[1] = (int)(v338.m256i_i16[8] << 8);
                                                                        v338.m256i_i64[2] = v338.m256i_i64[1];
                                                                        v245 = v338.m256i_i64[1].length;
                                                                        if ((v338.m256i_i32[6] >= v245) || (v338.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        v246 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                                        v338.m256i_i32[4] = *(v246 + v338.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v246, 2);
                                                                        v338.m256i_i64[3] = 255;
                                                                        v338.m256i_i64[1] = v338.m256i_u8[16];
                                                                        *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                                        v338.m256i_i64[0] = v338.m256i_i64[2];
                                                                        if (v343 < 0xFF) {
                                                                            v256 = v343 + 1;
        }
                                                                        if (v169 == 0) {
                                                                            // goto LABEL_348;
                                                                        }
                                                                        if ((((int)v337) >= v169.length) || (((int)v337) < 0)) {
                                                                            // goto LABEL_289;
                                                                        }
                                                                        SetLongArrayRegion(v169, (int)v337, 1, v338.m256i_i64[0]);
                                                                        v336 = v358;
                                                                        v337 = v336;
                                                                        if (((int)v358) >= v336) {
                                                                            xM.e = v169;
                                                                            v274 = new ConcurrentHashMap();
                                                                            if (v274 != 0) {
                                                                                if (v274 == 0) {
                                                                                    // goto LABEL_348;
                                                                                }
                                                                                super.<init>();
                                                                                xM.f = v274;
                                                                                v336 = 27836;
                                                                                v338.m256i_i64[0] = v14;
                                                                                v337 = xM.a ^ 0x2296AFEA5F641FE0;
                                                                                if (((int)(NativeSupport.raw(5974, v364))) == 0) {
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (lookup == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v280 = Object.lookup();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v282 = new Class[3];
                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v282[0] = MethodHandles.Lookup.class;
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v282[1] = String.class;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v282[2] = MethodType.class;
                                                                                    if (MethodType.methodType == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v289 = MethodType.methodType();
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
                                                                                    v280.findStatic();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                    if (Class.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v294 = new Class[2];
                                                                                    if (Integer.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Integer.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v294[0] = Integer.TYPE;
                                                                                    if (Long.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Long.TYPE == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v294[1] = Long.TYPE;
                                                                                    if (MethodType.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v304 = MethodType.methodType();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (Object.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v306 = new Object[3];
                                                                                    v306[0] = v280;
                                                                                    v306[1] = "d";
                                                                                    v306[2] = v304;
                                                                                    if (InternalUtil.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v364 = InternalUtil.invokeMethodHandle();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v364 = InternalUtil.spreadOf();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v312 = NewGlobalRef(v364);
                                                                                    v364 = sub_46EF4360ED20(env, 5974, v312);
                                                                                }
                                                                                v314 = new Object[2];
                                                                                v318 = Integer.valueOf();
                                                                                v314[0] = v318;
                                                                                v322 = Long.valueOf();
                                                                                v314[1] = v322;
                                                                                v326 = InternalUtil.invokeSpread();
                                                                                v336 = Pattern.compile(v326);
                                                                                xM.z = v336;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v264 = 0 + 1;
                                                                        }
                                                                        v362 = v264;
                                                                        v337 = v358;
                                                                        v265 = v358 + 8;
                                                                        v338.m256i_i32[0] = v358 + 8;
                                                                        v181 = v361 + 1;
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
                                        }
                                        v337 = v362 + v80;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v169 == 0) {
                                            // goto LABEL_348;
                                        }
                                        v336 = v169.charAt(v337);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v337) == 255) {
                                        } else {
                                            v106 = v337 + 1;
                                        }
                                        v78 = v336 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_348:
            // label LABEL_349:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
