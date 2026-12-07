package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/p0
public class p0 {

    private j0 R; // La/j0;
    private Function Y; // Ljava/util/function/Function;

    public p0(Function arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e736f60  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture n(String arg0) {
            long v9;
            long v13;
            long v17;
            long v23;
            long v34;
            long v37;
            long v40;
            long v46;
            long v49;
            long v52;
            long v56;
            long v62;
            long v64;
            long v70;
            long v72;
            long v74;
            long v75;
            long v77;

        if (((int)(NativeSupport.raw(24089, v72))) == 0) {
            v17 = Object.lookup();
            return null;
            new Class[0];
            v23 = MethodType.methodType();
            v70 = new Class[1];
            v70[0] = String.class;
            v64 = (int)(((int)(v70 >>> 32)) >>> 32);
            v74 = MethodType.methodType();
            v64 = 5;
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v34 = new Class[0];
            v74 = MethodType.methodType();
            v37 = new Class[6];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v37[3] = MethodType.class;
            v37[4] = MethodHandle.class;
            v37[5] = MethodType.class;
            v46 = MethodType.methodType();
            v70 = v17.findStatic();
            return null;
            v49 = new Class[2];
            v49[0] = p0.class;
            v49[1] = String.class;
            v52 = MethodType.methodType();
            v56 = new Object[6];
            v56[0] = v17;
            v56[1] = "get";
            v56[2] = v52;
            v56[3] = v23;
            v56[4] = v75;
            v56[5] = v74;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 24089, v62);
        }
        v9 = new Object[2];
        v9[0] = self;
        v9[1] = arg0;
        v13 = InternalUtil.invokeSpread();
        if (self.R != 0) {
            v77 = self.R.c(arg0);
        }
    }

    // native EA: 0x46ef3e737d70  ((Ljava/util/Collection;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture x(Collection arg0) {
            long v14;

        if (self.R != 0) {
            v14 = self.R.x(arg0, self.Y);
        }
            return v14 = self.R.x(arg0, self.Y);
    }

    // native EA: 0x46ef3e738000  ((Ljava/lang/String;)Ljava/lang/Object;)
    // lift confidence: high
    public Object k(String arg0) {
            long v12;

        if (self.R != 0) {
            v12 = self.R.G(arg0);
        }
            return v12 = self.R.G(arg0);
    }

    // native EA: 0x46ef3e7381e0  ((Ljava/lang/String;Ljava/lang/Object;)V)
    // lift confidence: high
    public void p(String arg0, Object arg1) {
        if (self.R != 0) {
            self.R.J(arg0, arg1);
        }
    }

    // native EA: 0x46ef3e7383b0  ((Ljava/util/function/Consumer;)V)
    // lift confidence: high
    public void B(Consumer arg0) {
        if (self.R != 0) {
            self.R.O(arg0);
        }
    }

    // native EA: 0x46ef3e738570  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    private CompletableFuture lambda$get$0(String arg0) {
            long v16;

        if (self.Y != 0) {
            v16 = self.Y.apply(arg0);
            if ((CompletableFuture.class == 0) || ((v16 instanceof CompletableFuture) != 0)) {
                return null;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
