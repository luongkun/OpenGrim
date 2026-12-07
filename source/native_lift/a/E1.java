package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/E1
public class E1 {

    static int[] F; // [I

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3839c6b0  (()V)
    // lift confidence: low
    private static void _9b09632f10c1641ac6952b046876bb8f() {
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
            long v39;
            long v40;
            long v45;
            long v46;
            long v47;
            int v53;
            String v54;
            long v55;
            long v57;
            String v58;
            Object v59;
            Object v60;
            long v61;
            long v62;
            long v66;
            int v68;
            long v73;
            int v75;
            long v80;
            int v82;
            long v87;
            int v89;
            long v98;
            int v100;
            byte v118;

        v5 = dB.values();
        if (v5 != 0) {
            if (v5.length >= 0) {
                v7 = new int[(int)v5.length];
                if (v7 == 0) {
                    return;
                }
                E1.F = v7;
                if (E1.class == 0) {
                    // goto LABEL_15;
                }
                if (E1.class == 0) {
                    // goto LABEL_15;
                }
                v15 = env;
                v16 = NativeSupport.raw(a1, E1.class, E1.F);
                if (NativeSupport.hasException()) {
                    // goto LABEL_15;
                }
                if (dB.class == 0) {
                    // goto LABEL_15;
                }
                if (dB.class == 0) {
                    // goto LABEL_15;
                }
                v15 = env;
                v66 = NativeSupport.raw(a1, dB.class, dB.a);
                if (NativeSupport.hasException()) {
                    // goto LABEL_15;
                }
                if (self.ordinal == 0) {
                    // goto LABEL_15;
                }
                if (v66 == 0) {
                    // goto LABEL_110;
                }
                v68 = v66.ordinal();
                if (NativeSupport.hasException()) {
                    // label LABEL_15:
                    v17 = NativeSupport.exceptionOccurred();
                    // label LABEL_16:
                    v20 = env;
                    if (NoSuchFieldError.class == 0) {
                        // goto LABEL_64;
                    }
                    if ((NativeSupport.raw(a1, v17, NoSuchFieldError.class)) == 0) {
                        // goto LABEL_65;
                    }
                    // goto LABEL_18;
                }
                if (v16 != 0) {
                    if ((v68 >= 0) && (v68 < v16.length)) {
                        NativeSupport.setIntArrayRegion(v16, (int)v68, 1, &1);
                        // label LABEL_18:
                        if (E1.class == 0) {
                            // goto LABEL_22;
                        }
                        if (E1.class == 0) {
                            // goto LABEL_22;
                        }
                        v24 = env;
                        v25 = NativeSupport.raw(a1, E1.class, E1.F);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (dB.class == 0) {
                            // goto LABEL_22;
                        }
                        if (dB.class == 0) {
                            // goto LABEL_22;
                        }
                        v24 = env;
                        v73 = NativeSupport.raw(a1, dB.class, dB.i);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (self.ordinal == 0) {
                            // goto LABEL_22;
                        }
                        if (v73 == 0) {
                            // goto LABEL_125;
                        }
                        v75 = v73.ordinal();
                        if (NativeSupport.hasException()) {
                            // label LABEL_22:
                            v26 = NativeSupport.exceptionOccurred();
                            // label LABEL_23:
                            v20 = env;
                            if (NoSuchFieldError.class == 0) {
                                // goto LABEL_64;
                            }
                            if ((NativeSupport.raw(a1, v26, NoSuchFieldError.class)) == 0) {
                                // goto LABEL_65;
                            }
                            // goto LABEL_25;
                        }
                        if (v25 != 0) {
                            if ((v75 >= 0) && (v75 < v25.length)) {
                                NativeSupport.setIntArrayRegion(v25, (int)v75, 1, &2);
                                // label LABEL_25:
                                if (E1.class == 0) {
                                    // goto LABEL_29;
                                }
                                if (E1.class == 0) {
                                    // goto LABEL_29;
                                }
                                v31 = env;
                                v32 = NativeSupport.raw(a1, E1.class, E1.F);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_29;
                                }
                                if (dB.class == 0) {
                                    // goto LABEL_29;
                                }
                                if (dB.class == 0) {
                                    // goto LABEL_29;
                                }
                                v31 = env;
                                v80 = NativeSupport.raw(a1, dB.class, dB.j);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_29;
                                }
                                if (self.ordinal == 0) {
                                    // goto LABEL_29;
                                }
                                if (v80 == 0) {
                                    // goto LABEL_130;
                                }
                                v82 = v80.ordinal();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_29:
                                    v33 = NativeSupport.exceptionOccurred();
                                    // label LABEL_30:
                                    v20 = env;
                                    if (NoSuchFieldError.class == 0) {
                                        // goto LABEL_64;
                                    }
                                    if ((NativeSupport.raw(a1, v33, NoSuchFieldError.class)) == 0) {
                                        // goto LABEL_65;
                                    }
                                    // goto LABEL_32;
                                }
                                if (v32 != 0) {
                                    if ((v82 >= 0) && (v82 < v32.length)) {
                                        NativeSupport.setIntArrayRegion(v32, (int)v82, 1, &3);
                                        // label LABEL_32:
                                        if (E1.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        if (E1.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        v38 = env;
                                        v39 = NativeSupport.raw(a1, E1.class, E1.F);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_36;
                                        }
                                        if (dB.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        if (dB.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        v38 = env;
                                        v87 = NativeSupport.raw(a1, dB.class, dB.F);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_36;
                                        }
                                        if (self.ordinal == 0) {
                                            // goto LABEL_36;
                                        }
                                        if (v87 == 0) {
                                            // goto LABEL_135;
                                        }
                                        v89 = v87.ordinal();
                                        if (NativeSupport.hasException()) {
                                            // label LABEL_36:
                                            v40 = NativeSupport.exceptionOccurred();
                                            // label LABEL_37:
                                            v20 = env;
                                            if (NoSuchFieldError.class == 0) {
                                                // goto LABEL_64;
                                            }
                                            if ((NativeSupport.raw(a1, v40, NoSuchFieldError.class)) == 0) {
                                                // goto LABEL_65;
                                            }
                                            // goto LABEL_39;
                                        }
                                        if (v39 != 0) {
                                            if ((v89 >= 0) && (v89 < v39.length)) {
                                                NativeSupport.setIntArrayRegion(v39, (int)v89, 1, &4);
                                                // label LABEL_39:
                                                if (E1.class == 0) {
                                                    // goto LABEL_43;
                                                }
                                                if (E1.class == 0) {
                                                    // goto LABEL_43;
                                                }
                                                v45 = env;
                                                v46 = NativeSupport.raw(a1, E1.class, E1.F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_43;
                                                }
                                                if (dB.class == 0) {
                                                    // goto LABEL_43;
                                                }
                                                if (dB.class == 0) {
                                                    // goto LABEL_43;
                                                }
                                                v45 = env;
                                                v98 = NativeSupport.raw(a1, dB.class, dB.u);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_43;
                                                }
                                                if (self.ordinal == 0) {
                                                    // goto LABEL_43;
                                                }
                                                if (v98 == 0) {
                                                    // goto LABEL_140;
                                                }
                                                v100 = v98.ordinal();
                                                if (NativeSupport.hasException()) {
                                                    // label LABEL_43:
                                                    v47 = NativeSupport.exceptionOccurred();
                                                    // goto LABEL_44;
                                                }
                                                if (v46 != 0) {
                                                    if ((v100 >= 0) && (v100 < v46.length)) {
                                                        NativeSupport.setIntArrayRegion(v46, (int)v100, 1, &5);
                                                        return;
                                                    }
                                                } else {
                                                    // label LABEL_140:
                                                }
                                                v45 = env;
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                // goto LABEL_43;
                                                v47 = NativeSupport.raw(a1);
                                                // label LABEL_44:
                                                v20 = env;
                                                if ((NativeSupport.raw(a1, v47, NoSuchFieldError.class)) != 0) {
                                                    return;
                                                }
                                                // label LABEL_65:
                                                Throw(v47);
                                                return;
                                                // label LABEL_64:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_65;
                                            }
                                        } else {
                                            // label LABEL_135:
                                        }
                                        v38 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_36;
                                        v40 = NativeSupport.raw(a1);
                                        // goto LABEL_37;
                                    }
                                } else {
                                    // label LABEL_130:
                                }
                                v31 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_29;
                                v33 = NativeSupport.raw(a1);
                                // goto LABEL_30;
                            }
                        } else {
                            // label LABEL_125:
                        }
                        v24 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_22;
                        v26 = NativeSupport.raw(a1);
                        // goto LABEL_23;
                    }
                } else {
                    // label LABEL_110:
                }
                v15 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_15;
                v17 = NativeSupport.raw(a1);
                // goto LABEL_16;
            }
            v53 = -v5.length;
            v54 = v118;
            do {
                *v54 = (v53 - (10 * 0xA)) | 0x30;
                v57 = 1 + 1;
                v58 = --v54;
                ++v55;
            } while (v53 > 9);
            *v58 = 45;
            if (v57 != 0) {
                v59 = &0;
                sub_46EF43749FB0(&0, v58, v57, 1);
                if ((*((&0) + 1)) >= 0x10) {
                }
            } else {
                *((&0) + 1) = 15;
                LOBYTE(0) = 0;
                v60 = &0;
            }
            if ((*((&0) + 1)) >= 0x10) {
                if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                    v62 = (*((&0) + 1)) + 1;
                } else {
                    v61 = *(0 - 8);
                    if (((long)((0 - 8) - v61)) >= 0x20) {
                        sub_46EF43B3873C(0, 0, 0, 0);
                        __debugbreak();
                    }
                    v62 = (*((&0) + 1)) + 40;
                }
                NativeSupport.raw(v61, v62);
            }
            *((&0) + 1) = 15;
        }
    }

}
