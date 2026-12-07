package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Bj
public class Bj extends Record {

    private Map xq; // Ljava/util/Map;
    private Map x8; // Ljava/util/Map;

    public Bj(Map arg0, Map arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef362b8af0  ((La/jQ;La/jQ;)La/Bj;)
    // lift confidence: low
    static Bj g(jQ arg0, jQ arg1) {
            long v9;
            byte v29;
            int v36;
            long v41;
            byte v62;
            int v67;
            long v71;
            long v81;
            long v85;
            long v87;
            long v88;

        if (LinkedHashMap.class == 0) {
            // goto LABEL_156;
        }
        v9 = new LinkedHashMap();
        if (v9 == 0) {
            // goto LABEL_156;
        }
        if (jQ.class == 0) {
            // goto LABEL_156;
        }
        if (self.Hq == 0) {
            // goto LABEL_156;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (self. >= init>) {
            // goto LABEL_156;
        }
        if (v9 != 0) {
            super.<init>(arg0.Hq());
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (jQ.class == 0) {
                // goto LABEL_156;
            }
            if (self.Hq == 0) {
                // goto LABEL_156;
            }
            v87 = arg1.Hq();
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (Map.class == 0) {
                // goto LABEL_156;
            }
            if (self.entrySet == 0) {
                // goto LABEL_156;
            }
            if (v87 != 0) {
                v87 = v87.entrySet();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                if (Set.class == 0) {
                    // goto LABEL_156;
                }
                if (self.iterator == 0) {
                    // goto LABEL_156;
                }
                if (v87 != 0) {
                    v87 = v87.iterator();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_156;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_156;
                    }
                    while (1) {
                        if (self.hasNext == 0) {
                            // goto LABEL_156;
                        }
                        if (v87 == 0) {
                            // goto LABEL_153;
                        }
                        v87 = (int)(v87.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_156;
                        }
                        if (((int)v87) == 0) {
                            v41 = new LinkedHashMap();
                            if (v41 != 0) {
                                if (arg0 == 0) {
                                    // goto LABEL_153;
                                }
                                if (v41 == 0) {
                                    // goto LABEL_153;
                                }
                                super.<init>(arg0.HB());
                                if (arg1 == 0) {
                                    // goto LABEL_153;
                                }
                                v87 = arg1.HB();
                                if (v87 == 0) {
                                    // goto LABEL_153;
                                }
                                v87 = v87.entrySet();
                                if (v87 == 0) {
                                    // goto LABEL_153;
                                }
                                v87 = v87.iterator();
                                while (1) {
                                    if (self.hasNext == 0) {
                                        break;
                                    }
                                    if (v87 == 0) {
                                        // goto LABEL_153;
                                    }
                                    v87 = (int)(v87.hasNext());
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (((int)v87) == 0) {
                                        v81 = new Bj();
                                        if (v81 != 0) {
                                            if (v81 == 0) {
                                                // goto LABEL_153;
                                            }
                                            super.<init>(v9, v41);
                                            if (0 != 0) {
                                                PopLocalFrame(v81);
                                            }
                                            return null;
                                        }
                                        // goto LABEL_156;
                                    }
                                    if (self.next == 0) {
                                        // goto LABEL_156;
                                    }
                                    if (v87 == 0) {
                                        // goto LABEL_153;
                                    }
                                    v87 = v87.next();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_156;
                                    }
                                    if (Map.Entry.class == 0) {
                                        // goto LABEL_156;
                                    }
                                    if ((v87 instanceof Map.Entry) == 0) {
                                        // goto LABEL_144;
                                    }
                                    if (Map.Entry.class == 0) {
                                        // goto LABEL_156;
                                    }
                                    if (self.getKey == 0) {
                                        // goto LABEL_156;
                                    }
                                    if (v87 == 0) {
                                        // goto LABEL_153;
                                    }
                                    v88 = v87.getKey();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_156;
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_156;
                                    }
                                    if ((v88 instanceof String) == 0) {
                                        // goto LABEL_144;
                                    }
                                    if (self.getValue == 0) {
                                        // goto LABEL_156;
                                    }
                                    if (v87 == 0) {
                                        // goto LABEL_153;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_156;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_156;
                                    }
                                    v62 = v87.getValue() instanceof Integer;
                                    if (v62 == 0) {
                                        // goto LABEL_129;
                                    }
                                    if (Map.class == 0) {
                                        // goto LABEL_156;
                                    }
                                    if (self.putIfAbsent == 0) {
                                        // goto LABEL_156;
                                    }
                                    if (v41 == 0) {
                                        // goto LABEL_153;
                                    }
                                    v87 = v41.putIfAbsent(v88);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_156;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_156;
                                    }
                                    if ((v87 instanceof Integer) == 0) {
                                        // goto LABEL_144;
                                    }
                                    if (v87 != 0) {
                                        if (Map.Entry.class == 0) {
                                            // goto LABEL_156;
                                        }
                                        if (self.getValue == 0) {
                                            // goto LABEL_156;
                                        }
                                        if (v87 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v88 = v87.getValue();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_156;
                                        }
                                        if (Integer.class == 0) {
                                            // goto LABEL_156;
                                        }
                                        if (self.equals == 0) {
                                            // goto LABEL_156;
                                        }
                                        if (v87 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v87 = v87.equals(v88);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_156;
                                        }
                                        if (((int)v87) == 0) {
                                            v85 = new IllegalArgumentException();
                                            if (v85 != 0) {
                                                // goto LABEL_133;
                                            }
                                            // goto LABEL_156;
                                        }
                                    }
                                    if (0 >= 0xFF) {
                                    } else {
                                        v67 = 0 + 1;
                                    }
                                    if (Iterator.class == 0) {
                                        // goto LABEL_156;
                                    }
                                }
                            }
                            // goto LABEL_156;
                        }
                        if (self.next == 0) {
                            // goto LABEL_156;
                        }
                        if (v87 == 0) {
                            // goto LABEL_153;
                        }
                        v87 = v87.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_156;
                        }
                        if (Map.Entry.class == 0) {
                            // goto LABEL_156;
                        }
                        if ((v87 instanceof Map.Entry) == 0) {
                            // goto LABEL_144;
                        }
                        if (Map.Entry.class == 0) {
                            // goto LABEL_156;
                        }
                        if (self.getKey == 0) {
                            // goto LABEL_156;
                        }
                        if (v87 == 0) {
                            // goto LABEL_153;
                        }
                        v88 = v87.getKey();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_156;
                        }
                        if (String.class == 0) {
                            // goto LABEL_156;
                        }
                        if ((v88 instanceof String) == 0) {
                            // goto LABEL_144;
                        }
                        if (self.getValue == 0) {
                            // goto LABEL_156;
                        }
                        if (v87 == 0) {
                            // goto LABEL_153;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_156;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_156;
                        }
                        v29 = v87.getValue() instanceof Integer;
                        if (v29 == 0) {
                            break;
                        }
                        if (Map.class == 0) {
                            // goto LABEL_156;
                        }
                        if (self.putIfAbsent == 0) {
                            // goto LABEL_156;
                        }
                        if (v9 == 0) {
                            // goto LABEL_153;
                        }
                        v87 = v9.putIfAbsent(v88);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_156;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_156;
                        }
                        if ((v87 instanceof Integer) == 0) {
                            // goto LABEL_144;
                        }
                        if (v87 != 0) {
                            if (Map.Entry.class == 0) {
                                // goto LABEL_156;
                            }
                            if (self.getValue == 0) {
                                // goto LABEL_156;
                            }
                            if (v87 == 0) {
                                // goto LABEL_153;
                            }
                            v88 = v87.getValue();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_156;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_156;
                            }
                            if (self.equals == 0) {
                                // goto LABEL_156;
                            }
                            if (v87 == 0) {
                                // goto LABEL_153;
                            }
                            v87 = v87.equals(v88);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_156;
                            }
                            if (((int)v87) == 0) {
                                if (IllegalArgumentException.class == 0) {
                                    // goto LABEL_156;
                                }
                                v71 = new IllegalArgumentException();
                                if (v71 == 0) {
                                    // goto LABEL_156;
                                }
                                // label LABEL_133:
                                if (Map.Entry.class == 0) {
                                    // goto LABEL_156;
                                }
                                if (self.getKey == 0) {
                                    // goto LABEL_156;
                                }
                                if (v87 == 0) {
                                    // goto LABEL_153;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_156;
                                }
                                if (String.class == 0) {
                                    // goto LABEL_156;
                                }
                                if ((v87.getKey() instanceof String) != 0) {
                                    if (v71 == 0) {
                                        // goto LABEL_153;
                                    }
                                    super.<init>(0);
                                    Throw(v71);
                                    // goto LABEL_156;
                                }
                                // label LABEL_144:
                                // label LABEL_145:
                                // goto LABEL_154;
                            }
                        }
                        if (0 >= 0xFF) {
                        } else {
                            v36 = 0 + 1;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_156;
                        }
                    }
                    // label LABEL_129:
                    // goto LABEL_145;
                }
            }
        }
        // label LABEL_153:
        // label LABEL_154:
        // label LABEL_156:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef362ba170  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v20;
            long v23;
            long v27;
            long v36;
            long v39;
            long v41;
            long v43;
            long v49;
            long v55;

        if (((int)(NativeSupport.raw(95659, v55))) == 0) {
            v10 = Object.lookup();
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = new Class[6];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = TypeDescriptor.class;
            v27[3] = Class.class;
            v27[4] = String.class;
            v27[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            return null;
            v10.findStatic();
            return null;
            v39 = new Class[1];
            v39[0] = Bj.class;
            v41 = MethodType.methodType();
            v43 = new Object[7];
            v43[0] = v10;
            v43[1] = "toString";
            v43[2] = v41;
            v43[3] = Bj.class;
            v43[4] = "xq;x8";
            v43[5] = v20;
            v43[6] = v23;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v49 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 95659, v49);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef362bab10  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v22;
            long v25;
            long v29;
            long v38;
            long v47;
            long v49;
            long v53;
            long v59;
            long v64;

        if (((int)(NativeSupport.raw(95660, v64))) == 0) {
            v12 = Object.lookup();
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = new Class[6];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = TypeDescriptor.class;
            v29[3] = Class.class;
            v29[4] = String.class;
            v29[5] = MethodHandle[].class;
            v38 = MethodType.methodType();
            v12.findStatic();
            v47 = new Class[1];
            v47[0] = Bj.class;
            v49 = MethodType.methodType();
            v53 = new Object[7];
            v53[0] = v12;
            v53[1] = "hashCode";
            v53[2] = v49;
            v53[3] = Bj.class;
            v53[4] = "xq;x8";
            v53[5] = v22;
            v53[6] = v25;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 95660, v59);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
            return v9.intValue();
    }

    // native EA: 0x46ef362bb580  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v24;
            long v26;
            long v29;
            long v30;
            long v39;
            long v47;
            long v50;
            long v52;
            long v54;
            long v60;
            long v65;

        if (((int)(NativeSupport.raw(95661, v65))) == 0) {
            v14 = Object.lookup();
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v29 = env;
            v30 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Bj.class, "x8", Map.class);
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v47 = new Class[2];
            v47[0] = Bj.class;
            v50 = env;
            NativeSupport.raw(a1, v47, 1);
            v52 = MethodType.methodType();
            v54 = new Object[7];
            v54[0] = v14;
            v54[1] = "equals";
            v54[2] = v52;
            v54[3] = Bj.class;
            v54[4] = "xq;x8";
            v54[5] = v24;
            v54[6] = v26;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 95661, v60);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef362bbff0  (()Ljava/util/Map;)
    // lift confidence: high
    public Map xq() {
            return self.xq;
    }

    // native EA: 0x46ef362bc0f0  (()Ljava/util/Map;)
    // lift confidence: high
    public Map x8() {
            return self.x8;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
