package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Vg
public class Vg {

    private int C; // I
    private int c; // I
    private CharSequence M; // Ljava/lang/CharSequence;
    private boolean t; // Z

    public Vg(int arg0, int arg1, CharSequence arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41cb8ca0  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int m(Object[] arg0) {
            return self.C;
    }

    // native EA: 0x46ef41cb8da0  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int U(Object[] arg0) {
            return self.c;
    }

    // native EA: 0x46ef41cb8ea0  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence X() {
            return self.M;
    }

    // native EA: 0x46ef41cb8fa0  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean w(Object[] arg0) {
            return (self.t != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
