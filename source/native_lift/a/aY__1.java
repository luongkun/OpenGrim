package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/aY
public class aY {

    private List E; // Ljava/util/List;
    private float y; // F
    private boolean w; // Z

    public aY(List arg0, float arg1, boolean arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef360f9070  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void k(Object[] arg0) {
            byte v8;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Float;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        arg0[0].floatValue();
                        self.y = arg0;
        }
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef360f9360  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void D(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Boolean;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        v11 = arg0[0].booleanValue();
                        self.w = v11;
        }
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef360f9640  (()Ljava/util/List;)
    // lift confidence: high
    public List y() {
            return self.E;
    }

    // native EA: 0x46ef360f9740  (()F)
    // lift confidence: high
    public float X() {
            return self.y;
    }

    // native EA: 0x46ef360f9850  (()Z)
    // lift confidence: high
    public boolean a() {
            return (self.w != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

}
