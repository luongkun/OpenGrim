package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJO
public class CJO extends CJQ {

    public static CJO i; // La/CJO;

    public CJO() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef376e0100  (()La/CJO;)
    // lift confidence: high
    public CJO D() {
            return CJO.i;
    }

    // native EA: 0x46ef376e01a0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    public boolean equals(Object arg0) {
        if ((arg0 != 0) && (CJO.class != 0)) {
            arg0 instanceof CJO;
        }
            return arg0 instanceof CJO;
    }

    // native EA: 0x46ef376e0200  (()I)
    // lift confidence: high
    public int hashCode() {
            return CJO.class.hashCode();
    }

    // native EA: 0x46ef376e02f0  (()La/CJQ;)
    // lift confidence: high
    public CJQ x() {
        if (self != 0) {
            self.D();
        }
            return self.D();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef376e0400  (()V)
    // lift confidence: low
    private static void _e210248f8600de80d3b20a0c4324fa47() {
            long v4;

        v4 = new CJO();
        if (v4 != 0) {
            super.<init>();
            CJO.i = v4;
        }
    }

}
