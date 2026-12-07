package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEJ
public class CEJ {

    private bv i; // La/bv;
    private boolean C; // Z
    private boolean w; // Z
    private boolean m; // Z
    private boolean W; // Z
    private boolean d; // Z
    private A5 P; // La/A5;

    public CEJ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3701f570  ((La/bv;)La/CEJ;)
    // lift confidence: high
    public CEJ C(bv arg0) {
            return self.i = arg0;
    }

    // native EA: 0x46ef3701f670  ((Z)La/CEJ;)
    // lift confidence: high
    public CEJ x(boolean arg0) {
            return self.C = arg0;
    }

    // native EA: 0x46ef3701f770  ((Z)La/CEJ;)
    // lift confidence: high
    public CEJ h(boolean arg0) {
            return self.w = arg0;
    }

    // native EA: 0x46ef3701f870  ((Z)La/CEJ;)
    // lift confidence: high
    public CEJ J(boolean arg0) {
            return self.m = arg0;
    }

    // native EA: 0x46ef3701f970  ((Z)La/CEJ;)
    // lift confidence: high
    public CEJ K(boolean arg0) {
            return self.W = arg0;
    }

    // native EA: 0x46ef3701fa70  ((Z)La/CEJ;)
    // lift confidence: high
    public CEJ l(boolean arg0) {
            return self.d = arg0;
    }

    // native EA: 0x46ef3701fb70  ((La/A5;)La/CEJ;)
    // lift confidence: high
    public CEJ l(A5 arg0) {
            return self.P = arg0;
    }

    // native EA: 0x46ef3701fc70  (()La/NY;)
    // lift confidence: low
    public NY W() {
            long v6;

        v6 = new NY();
        if (v6 != 0) {
            super.<init>(self);
        }
            return v6 = new NY();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
