package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/aj
public class aj {

    static int[] Y; // [I

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef35db1300  (()V)
    // lift confidence: low
    private static void _aa1ff7a9f3febe3d7ef8a4e29b7dbc5e() {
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
            int v46;
            String v47;
            long v48;
            long v50;
            String v51;
            Object v52;
            Object v53;
            long v54;
            long v55;
            long v59;
            int v61;
            long v66;
            int v68;
            long v73;
            int v75;
            long v80;
            int v82;
            byte v100;

        v5 = mh.values();
        if (v5 != 0) {
            if (v5.length >= 0) {
                v7 = new int[(int)v5.length];
                if (v7 == 0) {
                    return;
                }
                aj.Y = v7;
                if (aj.class == 0) {
                    // goto LABEL_15;
                }
                if (aj.class == 0) {
                    // goto LABEL_15;
                }
                v15 = env;
                v16 = NativeSupport.raw(a1, aj.class, aj.Y);
                if (NativeSupport.hasException()) {
                    // goto LABEL_15;
                }
                if (mh.class == 0) {
                    // goto LABEL_15;
                }
                if (mh.class == 0) {
                    // goto LABEL_15;
                }
                v15 = env;
                v59 = NativeSupport.raw(a1, mh.class, mh.s);
                if (NativeSupport.hasException()) {
                    // goto LABEL_15;
                }
                if (self.ordinal == 0) {
                    // goto LABEL_15;
                }
                if (v59 == 0) {
                    // goto LABEL_103;
                }
                v61 = v59.ordinal();
                if (NativeSupport.hasException()) {
                    // label LABEL_15:
                    v17 = NativeSupport.exceptionOccurred();
                    // label LABEL_16:
                    v20 = env;
                    if (NoSuchFieldError.class == 0) {
                        // goto LABEL_57;
                    }
                    if ((NativeSupport.raw(a1, v17, NoSuchFieldError.class)) == 0) {
                        // goto LABEL_58;
                    }
                    // goto LABEL_18;
                }
                if (v16 != 0) {
                    if ((v61 >= 0) && (v61 < v16.length)) {
                        NativeSupport.setIntArrayRegion(v16, (int)v61, 1, &1);
                        // label LABEL_18:
                        if (aj.class == 0) {
                            // goto LABEL_22;
                        }
                        if (aj.class == 0) {
                            // goto LABEL_22;
                        }
                        v24 = env;
                        v25 = NativeSupport.raw(a1, aj.class, aj.Y);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (mh.class == 0) {
                            // goto LABEL_22;
                        }
                        if (mh.class == 0) {
                            // goto LABEL_22;
                        }
                        v24 = env;
                        v66 = NativeSupport.raw(a1, mh.class, mh.x);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (self.ordinal == 0) {
                            // goto LABEL_22;
                        }
                        if (v66 == 0) {
                            // goto LABEL_107;
                        }
                        v68 = v66.ordinal();
                        if (NativeSupport.hasException()) {
                            // label LABEL_22:
                            v26 = NativeSupport.exceptionOccurred();
                            // label LABEL_23:
                            v20 = env;
                            if (NoSuchFieldError.class == 0) {
                                // goto LABEL_57;
                            }
                            if ((NativeSupport.raw(a1, v26, NoSuchFieldError.class)) == 0) {
                                // goto LABEL_58;
                            }
                            // goto LABEL_25;
                        }
                        if (v25 != 0) {
                            if ((v68 >= 0) && (v68 < v25.length)) {
                                NativeSupport.setIntArrayRegion(v25, (int)v68, 1, &2);
                                // label LABEL_25:
                                if (aj.class == 0) {
                                    // goto LABEL_29;
                                }
                                if (aj.class == 0) {
                                    // goto LABEL_29;
                                }
                                v31 = env;
                                v32 = NativeSupport.raw(a1, aj.class, aj.Y);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_29;
                                }
                                if (mh.class == 0) {
                                    // goto LABEL_29;
                                }
                                if (mh.class == 0) {
                                    // goto LABEL_29;
                                }
                                v31 = env;
                                v73 = NativeSupport.raw(a1, mh.class, mh.V);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_29;
                                }
                                if (self.ordinal == 0) {
                                    // goto LABEL_29;
                                }
                                if (v73 == 0) {
                                    // goto LABEL_112;
                                }
                                v75 = v73.ordinal();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_29:
                                    v33 = NativeSupport.exceptionOccurred();
                                    // label LABEL_30:
                                    v20 = env;
                                    if (NoSuchFieldError.class == 0) {
                                        // goto LABEL_57;
                                    }
                                    if ((NativeSupport.raw(a1, v33, NoSuchFieldError.class)) == 0) {
                                        // goto LABEL_58;
                                    }
                                    // goto LABEL_32;
                                }
                                if (v32 != 0) {
                                    if ((v75 >= 0) && (v75 < v32.length)) {
                                        NativeSupport.setIntArrayRegion(v32, (int)v75, 1, &3);
                                        // label LABEL_32:
                                        if (aj.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        if (aj.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        v38 = env;
                                        v39 = NativeSupport.raw(a1, aj.class, aj.Y);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_36;
                                        }
                                        if (mh.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        if (mh.class == 0) {
                                            // goto LABEL_36;
                                        }
                                        v38 = env;
                                        v80 = NativeSupport.raw(a1, mh.class, mh.P);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_36;
                                        }
                                        if (self.ordinal == 0) {
                                            // goto LABEL_36;
                                        }
                                        if (v80 == 0) {
                                            // goto LABEL_117;
                                        }
                                        v82 = v80.ordinal();
                                        if (NativeSupport.hasException()) {
                                            // label LABEL_36:
                                            v40 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_37;
                                        }
                                        if (v39 != 0) {
                                            if ((v82 >= 0) && (v82 < v39.length)) {
                                                NativeSupport.setIntArrayRegion(v39, (int)v82, 1, &4);
                                                return;
                                            }
                                        } else {
                                            // label LABEL_117:
                                        }
                                        v38 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_36;
                                        v40 = NativeSupport.raw(a1);
                                        // label LABEL_37:
                                        v20 = env;
                                        if ((NativeSupport.raw(a1, v40, NoSuchFieldError.class)) != 0) {
                                            return;
                                        }
                                        // label LABEL_58:
                                        Throw(v40);
                                        return;
                                        // label LABEL_57:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_58;
                                    }
                                } else {
                                    // label LABEL_112:
                                }
                                v31 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_29;
                                v33 = NativeSupport.raw(a1);
                                // goto LABEL_30;
                            }
                        } else {
                            // label LABEL_107:
                        }
                        v24 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_22;
                        v26 = NativeSupport.raw(a1);
                        // goto LABEL_23;
                    }
                } else {
                    // label LABEL_103:
                }
                v15 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_15;
                v17 = NativeSupport.raw(a1);
                // goto LABEL_16;
            }
            v46 = -v5.length;
            v47 = v100;
            do {
                *v47 = (v46 - (10 * 0xA)) | 0x30;
                v50 = 1 + 1;
                v51 = --v47;
                ++v48;
            } while (v46 > 9);
            *v51 = 45;
            if (v50 != 0) {
                v52 = &0;
                sub_46EF43749FB0(&0, v51, v50);
                if ((*((&0) + 1)) >= 0x10) {
                }
            } else {
                *((&0) + 1) = 15;
                LOBYTE(0) = 0;
                v53 = &0;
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
            *((&0) + 1) = 15;
        }
    }

}
