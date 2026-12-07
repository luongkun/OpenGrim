package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/v5
public class v5 {

    private int E; // I
    private String I; // Ljava/lang/String;
    private String O; // Ljava/lang/String;
    private boolean U; // Z

    public v5(int arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41c5b0c0  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int P(Object[] arg0) {
            return self.E;
    }

    // native EA: 0x46ef41c5b1c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String u() {
            return self.I;
    }

    // native EA: 0x46ef41c5b2c0  (()Ljava/lang/String;)
    // lift confidence: high
    public String N() {
            return self.O;
    }

    // native EA: 0x46ef41c5b3c0  (()Z)
    // lift confidence: high
    public boolean B() {
            return (self.U != 0);
    }

    // native EA: 0x46ef41c5b4c0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void B(Object[] arg0) {
            byte v19;
            int v22;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                if ((arg0[0] instanceof String) != 0) {
                    if (self == 0) {
                    }
                    self.O = arg0[0];
                    if (arg0.length <= 1) {
                        // goto LABEL_11;
                    }
                    v19 = arg0[1] instanceof Boolean;
                    if (v19 != 0) {
                        if (arg0[1] != 0) {
                            v22 = arg0[1].booleanValue();
                            self.U = v22;
                            return;
                        }
        }
                    // label LABEL_11:
                    return;
                }
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
