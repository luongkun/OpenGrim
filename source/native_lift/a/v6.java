package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/v6
public class v6 {

    static int[] D; // [I

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41c5b980  (()V)
    // lift confidence: low
    private static void _a52043ed8acccac9172c220df3811139() {
            long v5;
            int v6;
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
            int v39;
            String v40;
            long v41;
            long v43;
            String v44;
            Object v45;
            Object v46;
            long v47;
            long v48;
            long v52;
            int v54;
            long v59;
            int v61;
            long v66;
            int v68;
            byte v82;

        v5 = ie.values();
        if (v5 != 0) {
            if (v5.length >= 0) {
                v7 = new int[(int)v5.length];
                if (v7 == 0) {
                    return;
                }
                v6.D = v7;
                if (v6.class == 0) {
                    // goto LABEL_15;
                }
                if (v6.class == 0) {
                    // goto LABEL_15;
                }
                v15 = env;
                v16 = NativeSupport.raw(a1, v6.class, v6.D);
                if (NativeSupport.hasException()) {
                    // goto LABEL_15;
                }
                if (ie.class == 0) {
                    // goto LABEL_15;
                }
                if (ie.class == 0) {
                    // goto LABEL_15;
                }
                v15 = env;
                v52 = NativeSupport.raw(a1, ie.class, ie.K);
                if (NativeSupport.hasException()) {
                    // goto LABEL_15;
                }
                if (self.ordinal == 0) {
                    // goto LABEL_15;
                }
                if (v52 == 0) {
                    // goto LABEL_85;
                }
                v54 = v52.ordinal();
                if (NativeSupport.hasException()) {
                    // label LABEL_15:
                    v17 = NativeSupport.exceptionOccurred();
                    // label LABEL_16:
                    v20 = env;
                    if (NoSuchFieldError.class == 0) {
                        // goto LABEL_50;
                    }
                    if ((NativeSupport.raw(a1, v17, NoSuchFieldError.class)) == 0) {
                        // goto LABEL_51;
                    }
                    // goto LABEL_18;
                }
                if (v16 != 0) {
                    if ((v54 >= 0) && (v54 < v16.length)) {
                        NativeSupport.setIntArrayRegion(v16, (int)v54, 1, &1);
                        // label LABEL_18:
                        if (v6.class == 0) {
                            // goto LABEL_22;
                        }
                        if (v6.class == 0) {
                            // goto LABEL_22;
                        }
                        v24 = env;
                        v25 = NativeSupport.raw(a1, v6.class, v6.D);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (ie.class == 0) {
                            // goto LABEL_22;
                        }
                        if (ie.class == 0) {
                            // goto LABEL_22;
                        }
                        v24 = env;
                        v59 = NativeSupport.raw(a1, ie.class, ie.A);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (self.ordinal == 0) {
                            // goto LABEL_22;
                        }
                        if (v59 == 0) {
                            // goto LABEL_89;
                        }
                        v61 = v59.ordinal();
                        if (NativeSupport.hasException()) {
                            // label LABEL_22:
                            v26 = NativeSupport.exceptionOccurred();
                            // label LABEL_23:
                            v20 = env;
                            if (NoSuchFieldError.class == 0) {
                                // goto LABEL_50;
                            }
                            if ((NativeSupport.raw(a1, v26, NoSuchFieldError.class)) == 0) {
                                // goto LABEL_51;
                            }
                            // goto LABEL_25;
                        }
                        if (v25 != 0) {
                            if ((v61 >= 0) && (v61 < v25.length)) {
                                NativeSupport.setIntArrayRegion(v25, (int)v61, 1, &2);
                                // label LABEL_25:
                                if (v6.class == 0) {
                                    // goto LABEL_29;
                                }
                                if (v6.class == 0) {
                                    // goto LABEL_29;
                                }
                                v31 = env;
                                v32 = NativeSupport.raw(a1, v6.class, v6.D);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_29;
                                }
                                if (ie.class == 0) {
                                    // goto LABEL_29;
                                }
                                if (ie.class == 0) {
                                    // goto LABEL_29;
                                }
                                v31 = env;
                                v66 = NativeSupport.raw(a1, ie.class, ie.v);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_29;
                                }
                                if (self.ordinal == 0) {
                                    // goto LABEL_29;
                                }
                                if (v66 == 0) {
                                    // goto LABEL_94;
                                }
                                v68 = v66.ordinal();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_29:
                                    v33 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_30;
                                }
                                if (v32 != 0) {
                                    if ((v68 >= 0) && (v68 < v32.length)) {
                                        NativeSupport.setIntArrayRegion(v32, (int)v68, 1, &3);
                                        return;
                                    }
                                } else {
                                    // label LABEL_94:
                                }
                                v31 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_29;
                                v33 = NativeSupport.raw(a1);
                                // label LABEL_30:
                                v20 = env;
                                if ((NativeSupport.raw(a1, v33, NoSuchFieldError.class)) != 0) {
                                    return;
                                }
                                // label LABEL_51:
                                Throw(v33);
                                return;
                                // label LABEL_50:
                                NativeSupport.raw(a1);
                                // goto LABEL_51;
                            }
                        } else {
                            // label LABEL_89:
                        }
                        v24 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_22;
                        v26 = NativeSupport.raw(a1);
                        // goto LABEL_23;
                    }
                } else {
                    // label LABEL_85:
                }
                v15 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_15;
                v17 = NativeSupport.raw(a1);
                // goto LABEL_16;
            }
            v39 = -v5.length;
            v40 = v82;
            do {
                *v40 = (v39 - (10 * 0xA)) | 0x30;
                v43 = 1 + 1;
                v44 = --v40;
                ++v41;
            } while (v39 > 9);
            *v44 = 45;
            if (v43 != 0) {
                v45 = &0;
                sub_46EF43749FB0(&0, v44, v43);
                if ((*((&0) + 1)) >= 0x10) {
                }
            } else {
                *((&0) + 1) = 15;
                LOBYTE(0) = 0;
                v46 = &0;
            }
            if ((*((&0) + 1)) >= 0x10) {
                if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                    v48 = (*((&0) + 1)) + 1;
                } else {
                    v47 = *(0 - 8);
                    if (((long)((0 - 8) - v47)) >= 0x20) {
                        sub_46EF43B3873C(0, 0, 0, 0);
                        __debugbreak();
                    }
                    v48 = (*((&0) + 1)) + 40;
                }
                NativeSupport.raw(v47, v48);
            }
            *((&0) + 1) = 15;
        }
    }

}
