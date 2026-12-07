package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sI
public class sI {

    private int[] B; // [I
    private long D; // J

    // native EA: 0x46ef400ab8c0  (()[I)
    // lift confidence: high
    public int[] k() {
            return self.B;
    }

    // native EA: 0x46ef400ab9c0  (()J)
    // lift confidence: high
    public long D() {
            return self.D;
    }

    public sI(int[] arg0, long arg1) {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
