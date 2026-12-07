package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Cl
public class Cl extends Record {

    private float Y8; // F
    private float Yr; // F
    private pD Wm; // La/pD;
    private pD Wn; // La/pD;
    private pD WQ; // La/pD;
    private pD Wh; // La/pD;
    private pD Wr; // La/pD;
    private float YP; // F
    private float Yg; // F
    private float Yt; // F
    private float Yc; // F
    private float Ye; // F
    private float Yq; // F
    private pD WY; // La/pD;
    private od eh; // La/od;

    public Cl(float arg0, float arg1, pD arg2, pD arg3, pD arg4, pD arg5, pD arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, pD arg13, od arg14) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef377e6860  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v22;
            long v24;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v37;
            long v38;
            long v47;
            long v53;
            long v55;
            long v60;
            long v66;
            long v76;
            long v79;
            long v80;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;

        if (((int)(NativeSupport.raw(86264, v80))) == 0) {
            v10 = Object.lookup();
            v22 = env;
            NativeSupport.raw(a1, Float.class);
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v93 = MethodHandleNatives.linkMethodHandleConstant();
            v92 = MethodHandleNatives.linkMethodHandleConstant();
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v76 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v37 = env;
            v38 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Cl.class, "eh", od.class);
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = TypeDescriptor.class;
            v38[3] = Class.class;
            v38[4] = String.class;
            v38[5] = MethodHandle[].class;
            v47 = MethodType.methodType();
            v10.findStatic();
            return null;
            v53 = new Class[1];
            v53[0] = Cl.class;
            v55 = MethodType.methodType();
            v60 = new Object[20];
            v60[0] = v10;
            v60[1] = "toString";
            v60[2] = v55;
            v60[3] = Cl.class;
            v60[4] = "Y8;Yr;Wm;Wn;WQ;Wh;Wr;YP;Yg;Yt;Yc;Ye;Yq;WY;eh";
            v60[5] = v24;
            v60[6] = v27;
            v60[7] = v29;
            v60[8] = v30;
            v60[9] = v32;
            v60[10] = v98;
            v60[11] = v97;
            v60[12] = v96;
            v60[13] = v95;
            v60[14] = v94;
            v60[15] = v93;
            v60[16] = v92;
            v60[17] = v33;
            v60[18] = v79;
            v60[19] = v76;
            v80 = InternalUtil.invokeMethodHandle();
            v80 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(a1, 86264, v66);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef377e7ad0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v24;
            long v26;
            long v29;
            long v31;
            long v32;
            long v34;
            long v35;
            long v39;
            long v40;
            long v49;
            long v59;
            long v61;
            long v66;
            long v72;
            long v82;
            long v84;
            long v85;
            long v86;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;

        if (((int)(NativeSupport.raw(86266, v86))) == 0) {
            v12 = Object.lookup();
            v24 = env;
            NativeSupport.raw(a1, Float.class);
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v31 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = MethodHandleNatives.linkMethodHandleConstant();
            v34 = MethodHandleNatives.linkMethodHandleConstant();
            v103 = MethodHandleNatives.linkMethodHandleConstant();
            v102 = MethodHandleNatives.linkMethodHandleConstant();
            v101 = MethodHandleNatives.linkMethodHandleConstant();
            v100 = MethodHandleNatives.linkMethodHandleConstant();
            v99 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v85 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v35 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v39 = env;
            v40 = NativeSupport.raw(a1, 6, Class.class, 0, 1, Cl.class, "eh", od.class);
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = TypeDescriptor.class;
            v40[3] = Class.class;
            v40[4] = String.class;
            v40[5] = MethodHandle[].class;
            v49 = MethodType.methodType();
            v84 = v12.findStatic();
            v59 = new Class[1];
            v59[0] = Cl.class;
            v61 = MethodType.methodType();
            v66 = new Object[20];
            v66[0] = v12;
            v66[1] = "hashCode";
            v66[2] = v61;
            v66[3] = Cl.class;
            v66[4] = "Y8;Yr;Wm;Wn;WQ;Wh;Wr;YP;Yg;Yt;Yc;Ye;Yq;WY;eh";
            v66[5] = v26;
            v66[6] = v29;
            v66[7] = v31;
            v66[8] = v32;
            v66[9] = v34;
            v66[10] = v103;
            v66[11] = v102;
            v66[12] = v101;
            v66[13] = v100;
            v66[14] = v99;
            v66[15] = v98;
            v66[16] = v97;
            v66[17] = v85;
            v66[18] = v35;
            v66[19] = v82;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(a1, 86266, v72);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef377e8dd0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v26;
            long v27;
            long v29;
            long v35;
            long v36;
            long v38;
            long v41;
            long v50;
            long v57;
            long v60;
            long v62;
            long v63;
            long v69;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;

        if (((int)(NativeSupport.raw(86270, v80))) == 0) {
            v14 = Object.lookup();
            v26 = env;
            NativeSupport.raw(a1, Float.class);
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = MethodHandleNatives.linkMethodHandleConstant();
            v36 = MethodHandleNatives.linkMethodHandleConstant();
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v93 = MethodHandleNatives.linkMethodHandleConstant();
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v41 = new Class[6];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = TypeDescriptor.class;
            v41[3] = Class.class;
            v41[4] = String.class;
            v41[5] = MethodHandle[].class;
            v50 = MethodType.methodType();
            return false;
            v14.findStatic();
            v57 = new Class[2];
            v57[0] = Cl.class;
            v60 = env;
            NativeSupport.raw(a1, v57, 1);
            v62 = MethodType.methodType();
            v63 = new Object[20];
            v63[0] = v14;
            v63[1] = "equals";
            v63[2] = v62;
            v63[3] = Cl.class;
            v63[4] = "Y8;Yr;Wm;Wn;WQ;Wh;Wr;YP;Yg;Yt;Yc;Ye;Yq;WY;eh";
            v63[5] = v27;
            v63[6] = v29;
            v63[7] = v35;
            v63[8] = v36;
            v63[9] = v81;
            v63[10] = v98;
            v63[11] = v78;
            v63[12] = v97;
            v63[13] = v96;
            v63[14] = v95;
            v63[15] = v94;
            v63[16] = v93;
            v63[17] = v77;
            v63[18] = v79;
            v63[19] = v38;
            v80 = InternalUtil.invokeMethodHandle();
            v80 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(a1, 86270, v69);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef377ea110  (()F)
    // lift confidence: high
    public float Y8() {
            return self.Y8;
    }

    // native EA: 0x46ef377ea220  (()F)
    // lift confidence: high
    public float Yr() {
            return self.Yr;
    }

    // native EA: 0x46ef377ea330  (()La/pD;)
    // lift confidence: high
    public pD Wm() {
            return self.Wm;
    }

    // native EA: 0x46ef377ea430  (()La/pD;)
    // lift confidence: high
    public pD Wn() {
            return self.Wn;
    }

    // native EA: 0x46ef377ea530  (()La/pD;)
    // lift confidence: high
    public pD WQ() {
            return self.WQ;
    }

    // native EA: 0x46ef377ea630  (()La/pD;)
    // lift confidence: high
    public pD Wh() {
            return self.Wh;
    }

    // native EA: 0x46ef377ea730  (()La/pD;)
    // lift confidence: high
    public pD Wr() {
            return self.Wr;
    }

    // native EA: 0x46ef377ea830  (()F)
    // lift confidence: high
    public float YP() {
            return self.YP;
    }

    // native EA: 0x46ef377ea940  (()F)
    // lift confidence: high
    public float Yg() {
            return self.Yg;
    }

    // native EA: 0x46ef377eaa50  (()F)
    // lift confidence: high
    public float Yt() {
            return self.Yt;
    }

    // native EA: 0x46ef377eab60  (()F)
    // lift confidence: high
    public float Yc() {
            return self.Yc;
    }

    // native EA: 0x46ef377eac70  (()F)
    // lift confidence: high
    public float Ye() {
            return self.Ye;
    }

    // native EA: 0x46ef377ead80  (()F)
    // lift confidence: high
    public float Yq() {
            return self.Yq;
    }

    // native EA: 0x46ef377eae90  (()La/pD;)
    // lift confidence: high
    public pD WY() {
            return self.WY;
    }

    // native EA: 0x46ef377eaf90  (()La/od;)
    // lift confidence: high
    public od eh() {
            return self.eh;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
