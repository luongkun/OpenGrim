package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNF
public class CNF {

    static int[] V; // [I
    static int[] y; // [I
    static int[] A; // [I

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37891770  (()V)
    // lift confidence: low
    private static void _36c01f1bfd55bdf1ec00fbc66d02100f() {
            long v5;
            long v7;
            long v15;
            long v16;
            long v17;
            long v20;
            long v24;
            long v25;
            long v26;
            long v31;
            long v32;
            long v33;
            long v38;
            long v40;
            long v48;
            long v49;
            long v50;
            long v55;
            long v56;
            long v57;
            long v62;
            long v64;
            long v72;
            long v73;
            long v74;
            long v79;
            long v80;
            long v81;
            long v86;
            long v87;
            long v88;
            int v94;
            String v95;
            long v96;
            long v98;
            String v99;
            Object v100;
            Object v101;
            long v102;
            long v103;
            long v107;
            int v109;
            long v114;
            int v116;
            long v121;
            int v123;
            long v143;
            int v145;
            long v150;
            int v152;
            long v168;
            int v170;
            long v175;
            int v177;
            long v182;
            int v184;
            byte v198;
            Object[] v199 = new Object[4];
            Object[] v200 = new Object[4];

        v5 = dt.values();
        if (v5 == 0) {
            // goto LABEL_86;
        }
        if (v5.length < 0) {
            v94 = -v5.length;
            v95 = v198;
            do {
                *v95 = (v94 - (10 * 0xA)) | 0x30;
                v98 = 1 + 1;
                v99 = --v95;
                ++v96;
            } while (v94 > 9);
            *v99 = 45;
            if (v98 != 0) {
                v100 = &0;
                sub_46EF43749FB0(&0, v99, v98, 1);
                if ((*((&0) + 1)) >= 0x10) {
                }
            } else {
                *((&0) + 1) = 15;
                LOBYTE(0) = 0;
                v101 = &0;
            }
            if ((*((&0) + 1)) >= 0x10) {
                if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                    v103 = (*((&0) + 1)) + 1;
                } else {
                    v102 = *(0 - 8);
                    if (((long)((0 - 8) - v102)) >= 0x20) {
                        sub_46EF43B3873C(0, 0, 0, 0);
                        // label LABEL_184:
                        // goto LABEL_185;
                    }
                    v103 = (*((&0) + 1)) + 40;
                }
                NativeSupport.raw(v102, v103);
            }
            *((&0) + 1) = 15;
            return;
        }
        v7 = new int[(int)v5.length];
        if (v7 == 0) {
            return;
        }
        CNF.A = v7;
        if (CNF.class == 0) {
            // goto LABEL_15;
        }
        if (CNF.class == 0) {
            // goto LABEL_15;
        }
        v15 = env;
        if (CNF.A == 0) {
            // goto LABEL_141;
        }
        v16 = NativeSupport.raw(a1, CNF.class, CNF.A);
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if (dt.class == 0) {
            // goto LABEL_15;
        }
        if (dt.class == 0) {
            // goto LABEL_15;
        }
        v15 = env;
        if (dt.i == 0) {
            // goto LABEL_141;
        }
        v107 = NativeSupport.raw(a1, dt.class, dt.i);
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if (self.ordinal == 0) {
            // goto LABEL_15;
        }
        if (v107 == 0) {
            // goto LABEL_138;
        }
        v109 = v107.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_15:
            v17 = NativeSupport.exceptionOccurred();
            // label LABEL_16:
            v20 = env;
            if (NoSuchFieldError.class == 0) {
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1, v17, NoSuchFieldError.class)) == 0) {
                // goto LABEL_104;
            }
            // goto LABEL_18;
        }
        if (v16 == 0) {
            // label LABEL_138:
            // goto LABEL_139;
        }
        if ((v109 < 0) || (v109 >= v16.length)) {
            // label LABEL_139:
            v15 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_15;
            // label LABEL_141:
            v17 = NativeSupport.raw(a1);
            // goto LABEL_16;
        }
        NativeSupport.setIntArrayRegion(v16, (int)v109, 1, &1);
        // label LABEL_18:
        if (CNF.class == 0) {
            // goto LABEL_22;
        }
        if (CNF.class == 0) {
            // goto LABEL_22;
        }
        v24 = env;
        if (CNF.A == 0) {
            // goto LABEL_149;
        }
        v25 = NativeSupport.raw(a1, CNF.class, CNF.A);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (dt.class == 0) {
            // goto LABEL_22;
        }
        if (dt.class == 0) {
            // goto LABEL_22;
        }
        v24 = env;
        if (dt.F == 0) {
            // goto LABEL_149;
        }
        v114 = NativeSupport.raw(a1, dt.class, dt.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (self.ordinal == 0) {
            // goto LABEL_22;
        }
        if (v114 == 0) {
            // goto LABEL_146;
        }
        v116 = v114.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_22:
            v26 = NativeSupport.exceptionOccurred();
            // label LABEL_23:
            v20 = env;
            if (NoSuchFieldError.class == 0) {
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1, v26, NoSuchFieldError.class)) == 0) {
                // goto LABEL_104;
            }
            // goto LABEL_25;
        }
        if (v25 == 0) {
            // label LABEL_146:
            // goto LABEL_147;
        }
        if ((v116 < 0) || (v116 >= v25.length)) {
            // label LABEL_147:
            v24 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_22;
            // label LABEL_149:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_23;
        }
        NativeSupport.setIntArrayRegion(v25, (int)v116, 1, &2);
        // label LABEL_25:
        if (CNF.class == 0) {
            // goto LABEL_29;
        }
        if (CNF.class == 0) {
            // goto LABEL_29;
        }
        v31 = env;
        if (CNF.A == 0) {
            // goto LABEL_154;
        }
        v32 = NativeSupport.raw(a1, CNF.class, CNF.A);
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (dt.class == 0) {
            // goto LABEL_29;
        }
        if (dt.class == 0) {
            // goto LABEL_29;
        }
        v31 = env;
        if (dt.s == 0) {
            // goto LABEL_154;
        }
        v121 = NativeSupport.raw(a1, dt.class, dt.s);
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (self.ordinal == 0) {
            // goto LABEL_29;
        }
        if (v121 == 0) {
            // goto LABEL_151;
        }
        v123 = v121.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_29:
            v33 = NativeSupport.exceptionOccurred();
            // label LABEL_30:
            v20 = env;
            if (NoSuchFieldError.class == 0) {
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1, v33, NoSuchFieldError.class)) == 0) {
                // goto LABEL_104;
            }
            // goto LABEL_32;
        }
        if (v32 == 0) {
            // label LABEL_151:
            // goto LABEL_152;
        }
        if ((v123 < 0) || (v123 >= v32.length)) {
            // label LABEL_152:
            v31 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_29;
            // label LABEL_154:
            v33 = NativeSupport.raw(a1);
            // goto LABEL_30;
        }
        NativeSupport.setIntArrayRegion(v32, (int)v123, 1, &3);
        // label LABEL_32:
        v38 = OJ.values();
        if (v38 == 0) {
            // goto LABEL_86;
        }
        if (v38.length < 0) {
            sub_46EF43746ED0(stack, (int)v38.length);
            if (v199[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            return;
        }
        v40 = new int[(int)v38.length];
        if (v40 == 0) {
            return;
        }
        CNF.y = v40;
        if (CNF.class == 0) {
            // goto LABEL_45;
        }
        if (CNF.class == 0) {
            // goto LABEL_45;
        }
        v48 = env;
        if (CNF.y == 0) {
            // goto LABEL_187;
        }
        v49 = NativeSupport.raw(a1, CNF.class, CNF.y);
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (OJ.class == 0) {
            // goto LABEL_45;
        }
        if (OJ.class == 0) {
            // goto LABEL_45;
        }
        v48 = env;
        if (OJ.C == 0) {
            // goto LABEL_187;
        }
        v143 = NativeSupport.raw(a1, OJ.class, OJ.C);
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (self.ordinal == 0) {
            // goto LABEL_45;
        }
        if (v143 == 0) {
            // goto LABEL_184;
        }
        v145 = v143.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_45:
            v50 = NativeSupport.exceptionOccurred();
            // label LABEL_46:
            v20 = env;
            if (NoSuchFieldError.class == 0) {
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1, v50, NoSuchFieldError.class)) == 0) {
                // goto LABEL_104;
            }
            // goto LABEL_48;
        }
        if (v49 == 0) {
            // goto LABEL_184;
        }
        if ((v145 < 0) || (v145 >= v49.length)) {
            // label LABEL_185:
            v48 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_45;
            // label LABEL_187:
            v50 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        NativeSupport.setIntArrayRegion(v49, (int)v145, 1, &1);
        // label LABEL_48:
        if (CNF.class == 0) {
            // goto LABEL_52;
        }
        if (CNF.class == 0) {
            // goto LABEL_52;
        }
        v55 = env;
        if (CNF.y == 0) {
            // goto LABEL_191;
        }
        v56 = NativeSupport.raw(a1, CNF.class, CNF.y);
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (OJ.class == 0) {
            // goto LABEL_52;
        }
        if (OJ.class == 0) {
            // goto LABEL_52;
        }
        v55 = env;
        if (OJ.Z == 0) {
            // goto LABEL_191;
        }
        v150 = NativeSupport.raw(a1, OJ.class, OJ.Z);
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (self.ordinal == 0) {
            // goto LABEL_52;
        }
        if (v150 == 0) {
            // goto LABEL_188;
        }
        v152 = v150.ordinal();
        if (v56 != 0) {
            if ((v152 >= 0) && (v152 < v56.length)) {
                NativeSupport.setIntArrayRegion(v56, (int)v152, 1, &2);
                // goto LABEL_55;
            }
            // label LABEL_189:
            v55 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_52;
            // label LABEL_191:
            v57 = NativeSupport.raw(a1);
            // goto LABEL_53;
        }
        // label LABEL_188:
        // goto LABEL_189;
        // label LABEL_52:
        v57 = NativeSupport.exceptionOccurred();
        // label LABEL_53:
        v20 = env;
        if (NoSuchFieldError.class == 0) {
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1, v57, NoSuchFieldError.class)) == 0) {
            // goto LABEL_104;
        }
        // label LABEL_55:
        v62 = Y.values();
        if (v62 == 0) {
            // label LABEL_86:
            return;
        }
        if (v62.length >= 0) {
            v64 = new int[(int)v62.length];
            if (v64 == 0) {
                return;
            }
            CNF.V = v64;
            if (CNF.class == 0) {
                // goto LABEL_68;
            }
            if (CNF.class == 0) {
                // goto LABEL_68;
            }
            v72 = env;
            v73 = NativeSupport.raw(a1, CNF.class, CNF.V);
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (Y.class == 0) {
                // goto LABEL_68;
            }
            if (Y.class == 0) {
                // goto LABEL_68;
            }
            v72 = env;
            v168 = NativeSupport.raw(a1, Y.class, Y.s);
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (self.ordinal == 0) {
                // goto LABEL_68;
            }
            if (v168 == 0) {
                // goto LABEL_227;
            }
            v170 = v168.ordinal();
            if (NativeSupport.hasException()) {
                // label LABEL_68:
                v74 = NativeSupport.exceptionOccurred();
                // label LABEL_69:
                v20 = env;
                if (NoSuchFieldError.class == 0) {
                    // goto LABEL_103;
                }
                if ((NativeSupport.raw(a1, v74, NoSuchFieldError.class)) == 0) {
                    // goto LABEL_104;
                }
                // goto LABEL_71;
            }
            if (v73 != 0) {
                if ((v170 >= 0) && (v170 < v73.length)) {
                    NativeSupport.setIntArrayRegion(v73, (int)v170, 1, &1);
                    // label LABEL_71:
                    if (CNF.class == 0) {
                        // goto LABEL_75;
                    }
                    if (CNF.class == 0) {
                        // goto LABEL_75;
                    }
                    v79 = env;
                    v80 = NativeSupport.raw(a1, CNF.class, CNF.V);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_75;
                    }
                    if (Y.class == 0) {
                        // goto LABEL_75;
                    }
                    if (Y.class == 0) {
                        // goto LABEL_75;
                    }
                    v79 = env;
                    v175 = NativeSupport.raw(a1, Y.class, Y.C);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_75;
                    }
                    if (self.ordinal == 0) {
                        // goto LABEL_75;
                    }
                    if (v175 == 0) {
                        // goto LABEL_231;
                    }
                    v177 = v175.ordinal();
                    if (NativeSupport.hasException()) {
                        // label LABEL_75:
                        v81 = NativeSupport.exceptionOccurred();
                        // label LABEL_76:
                        v20 = env;
                        if (NoSuchFieldError.class == 0) {
                            // goto LABEL_103;
                        }
                        if ((NativeSupport.raw(a1, v81, NoSuchFieldError.class)) == 0) {
                            // goto LABEL_104;
                        }
                        // goto LABEL_78;
                    }
                    if (v80 != 0) {
                        if ((v177 >= 0) && (v177 < v80.length)) {
                            NativeSupport.setIntArrayRegion(v80, (int)v177, 1, &2);
                            // label LABEL_78:
                            if (CNF.class == 0) {
                                // goto LABEL_82;
                            }
                            if (CNF.class == 0) {
                                // goto LABEL_82;
                            }
                            v86 = env;
                            v87 = NativeSupport.raw(a1, CNF.class, CNF.V);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_82;
                            }
                            if (Y.class == 0) {
                                // goto LABEL_82;
                            }
                            if (Y.class == 0) {
                                // goto LABEL_82;
                            }
                            v86 = env;
                            v182 = NativeSupport.raw(a1, Y.class, Y.B);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_82;
                            }
                            if (self.ordinal == 0) {
                                // goto LABEL_82;
                            }
                            if (v182 == 0) {
                                // goto LABEL_236;
                            }
                            v184 = v182.ordinal();
                            if (NativeSupport.hasException()) {
                                // label LABEL_82:
                                v88 = NativeSupport.exceptionOccurred();
                                // goto LABEL_83;
                            }
                            if (v87 != 0) {
                                if ((v184 >= 0) && (v184 < v87.length)) {
                                    NativeSupport.setIntArrayRegion(v87, (int)v184, 1, &3);
                                    return;
                                }
                            } else {
                                // label LABEL_236:
                            }
                            v86 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_82;
                            v88 = NativeSupport.raw(a1);
                            // label LABEL_83:
                            v20 = env;
                            if ((NativeSupport.raw(a1, v88, NoSuchFieldError.class)) != 0) {
                                return;
                            }
                            // label LABEL_104:
                            Throw(v88);
                            return;
                            // label LABEL_103:
                            NativeSupport.raw(a1);
                            // goto LABEL_104;
                        }
                    } else {
                        // label LABEL_231:
                    }
                    v79 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_75;
                    v81 = NativeSupport.raw(a1);
                    // goto LABEL_76;
                }
            } else {
                // label LABEL_227:
            }
            v72 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_68;
            v74 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        sub_46EF43746ED0(stack, (int)v62.length);
        if (v200[3] >= 0x10) {
        }
        NativeSupport.raw(stack);
    }

}
