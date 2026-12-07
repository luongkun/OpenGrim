package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Wx
public class Wx implements v8 {

     v8 val$delegate; // La/v8;
     Supplier val$source; // Ljava/util/function/Supplier;
    private static long a; // J

    public Wx(CFz arg0, v8 arg1, Supplier arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42387760  ((Ljava/lang/String;)La/Oo;)
    // lift confidence: high
    public Oo Y(String arg0) {
            long v12;

        if (self.val$delegate != 0) {
            v12 = self.val$delegate.Y(arg0);
        }
            return v12 = self.val$delegate.Y(arg0);
    }

    // native EA: 0x46ef42387940  ((Ljava/lang/String;)Ljava/util/List;)
    // lift confidence: low
    public List a(String arg0) {
            int v11;
            byte v23;
            long v27;
            long v31;
            long v35;
            long v44;
            long v50;
            long v62;
            long v70;
            long v72;
            long v73;
            long v78;
            long v81;
            long v89;
            long v95;
            long v102;
            long v106;
            long v112;
            long v119;
            long v120;
            long v121;
            long v123;
            long v124;
            long v125;

        v119.m256i_i64[0] = Wx.a;
        v119.m256i_i64[2] = 0x189200000002;
        v119.m256i_i64[0] = 0x6136C226CC24;
        v119.m256i_i64[1] = arg0;
        v119.m256i_i64[2] = new Object[v119.m256i_u32[4]];
        if (v119.m256i_i64[2] == 0) {
            return null;
        }
        *(v119.m256i_u64[2]) = *(v119.m256i_u64[1]);
        v11 = *(v119.m256i_u64[2]);
        v119.m256i_i64[1] = v119.m256i_i64[3];
        v119.m256i_i64[2] = v119.m256i_i64[3];
        v120 = 1;
        v119.m256i_i64[3] = v120;
        if (v119.m256i_i64[1] == 0) {
            // goto LABEL_46;
        }
        *((v11) + 1)[0] = /*value unresolved*/ null;
        *(v119.m256i_u64[1]) = *v119.m256i_i8;
        v119.m256i_i64[0] = v119.m256i_i64[2];
        *(v119.m256i_u64[2]) = *(v119.m256i_u64[1]);
        v119.m256i_i64[1] = v119.m256i_i64[3];
        v119.m256i_i64[2] = Long.valueOf(v119.m256i_u64[2]);
        v119.m256i_i32[6] = 0;
        v119.m256i_i64[2] = v119.m256i_i64[3];
        v119.m256i_i64[3] = v119.m256i_i64[2];
        v119.m256i_i64[1][0] = /*value unresolved*/ null;
        v119.m256i_i64[0] = CFz.v(v119);
        v119.m256i_i64[0] = self;
        if (self == 0) {
        }
        v119.m256i_i64[0] = v119.m256i_i64[0].val$source;
        if (v119.m256i_i64[0] == 0) {
            // goto LABEL_46;
        }
        v119.m256i_i64[0] = v119.m256i_i64[0].get();
        v23 = v119.m256i_i64[0] instanceof Collection;
        if (v23 == 0) {
            // label LABEL_47:
            return null;
        }
        if (v119.m256i_i64[0] == 0) {
            // goto LABEL_46;
        }
        v119.m256i_i64[0] = v119.m256i_i64[0].stream();
        v119.m256i_i64[1] = v119.m256i_i64[0];
        v119.m256i_i64[2] = v119.m256i_i64[0] ^ 0x658FED60F629;
        if (((int)(NativeSupport.raw(60203, v121))) == 0) {
            v44 = Object.lookup();
            v50 = new Class[1];
            v50[0] = Object.class;
            v125 = MethodType.methodType();
            v62 = new Class[3];
            v62[0] = String.class;
            v62[1] = Long.TYPE;
            v70 = env;
            NativeSupport.raw(a1, v62, 2);
            v72 = MethodType.methodType();
            v73 = MethodHandleNatives.linkMethodHandleConstant();
            v78 = new Class[1];
            v78[0] = String.class;
            v124 = MethodType.methodType();
            return null;
            v81 = new Class[6];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v81[3] = MethodType.class;
            v81[4] = MethodHandle.class;
            v81[5] = MethodType.class;
            v89 = MethodType.methodType();
            return null;
            v123 = v44.findStatic();
            return null;
            v95 = new Class[2];
            v95[0] = String.class;
            v95[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v106 = new Object[6];
            v106[0] = v44;
            v106[1] = "test";
            v106[2] = v102;
            v106[3] = v125;
            v106[4] = v73;
            v106[5] = v124;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 60203, v112);
        }
        v27 = new Object[2];
        v27[0] = v119.m256i_i64[1];
        v31 = Long.valueOf();
        v27[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v119.m256i_i64[1] = v35;
        if (v119.m256i_i64[0] == 0) {
            // label LABEL_46:
            // goto LABEL_47;
        }
        v119.m256i_i64[0] = v119.m256i_i64[0].filter(v119.m256i_u64[1]);
        if (v119.m256i_i64[0] != 0) {
            v119.m256i_i64[0] = v119.m256i_i64[0].toList();
            return null;
        }
        // goto LABEL_46;
    }

    // native EA: 0x46ef42388ee0  ((Ljava/lang/String;JLjava/lang/String;)Z)
    // lift confidence: low
    private static boolean lambda$suggestions$0(String arg0, long arg1, String arg2) {
            long v24;
            long v25;

        v24.m256i_i64[0] = (arg1 ^ Wx.a) ^ 0x24B8BC363C18;
        v24.m256i_i64[1] = arg2;
        v24.m256i_i64[2] = new Object[2];
        if (v24.m256i_i64[2] != 0) {
            *(v24.m256i_u64[2]) = *(v24.m256i_u64[1]);
            v24.m256i_i64[1] = v24.m256i_i64[3];
            v25 = 1;
            v24.m256i_i64[3] = v25;
            if (v24.m256i_i64[1] == 0) {
                // label LABEL_20:
                return false;
            }
            v24.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v24.m256i_u64[1]) = *v24.m256i_i8;
            v24.m256i_i64[0] = v24.m256i_i64[2];
            *(v24.m256i_u64[2]) = *(v24.m256i_u64[1]);
            v24.m256i_i64[1] = v24.m256i_i64[3];
            v24.m256i_i64[2] = Long.valueOf(v24.m256i_u64[2]);
            v24.m256i_i32[6] = 0;
            v24.m256i_i64[2] = v24.m256i_i64[3];
            v24.m256i_i64[3] = v24.m256i_i64[2];
            v24.m256i_i64[1][0] = /*value unresolved*/ null;
            v24.m256i_i64[0] = CFz.v(v24);
            v24.m256i_i64[1] = arg0;
            if (v24.m256i_i64[0] != 0) {
                v24.m256i_i32[0] = v24.m256i_i64[0].startsWith(v24.m256i_u64[1]);
                return false;
            }
            // goto LABEL_20;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef423892c0  (()V)
    // lift confidence: high
    private static void _769e1144da12d5409901c352adc51e1f() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Wx.a = odd.ux(v5.lookupClass());
        }
    }

}
