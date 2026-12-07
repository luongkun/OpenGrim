package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/EP
public class EP extends E0 {

    private String P; // Ljava/lang/String;
    private mz q; // La/mz;
    private String H; // Ljava/lang/String;
    private boolean N; // Z

    public EP(String arg0, mz arg1, String arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3860dcb0  (()Ljava/lang/String;)
    // lift confidence: high
    public String J() {
            return self.P;
    }

    // native EA: 0x46ef3860ddb0  (()La/mz;)
    // lift confidence: high
    public mz O() {
            return self.q;
    }

    // native EA: 0x46ef3860deb0  (()Ljava/lang/String;)
    // lift confidence: high
    public String i() {
            return self.H;
    }

    // native EA: 0x46ef3860dfb0  (()Z)
    // lift confidence: high
    public boolean o() {
            return (self.N != 0);
    }

    // native EA: 0x46ef3860e0b0  ((Z)La/EP;)
    // lift confidence: high
    public EP I(boolean arg0) {
            return self.N = arg0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
