package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sm
public class sm {

    public static Queue f; // Ljava/util/Queue;

    public sm() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40110b60  ((La/N9;)V)
    // lift confidence: low
    public static void V(N9 arg0) {
            long v9;
            long v20;

        v9 = new Im();
        if (v9 != 0) {
            super.<init>(arg0, sn.Z);
            if (sm.f != 0) {
                v20 = sm.f.add(v9);
        }
        }
    }

    // native EA: 0x46ef40110e40  ((La/N9;)V)
    // lift confidence: low
    public static void o(N9 arg0) {
            long v9;
            long v20;

        v9 = new Im();
        if (v9 != 0) {
            super.<init>(arg0, sn.y);
            if (sm.f != 0) {
                v20 = sm.f.add(v9);
        }
        }
    }

    // native EA: 0x46ef40111120  ((La/N9;)V)
    // lift confidence: low
    public static void e(N9 arg0) {
            long v9;
            long v20;

        v9 = new Im();
        if (v9 != 0) {
            super.<init>(arg0, sn.W);
            if (sm.f != 0) {
                v20 = sm.f.add(v9);
        }
        }
    }

    // native EA: 0x46ef40111400  ((La/N9;La/N9;)V)
    // lift confidence: low
    public static void G(N9 arg0, N9 arg1) {
            long v11;
            long v22;

        v11 = new Im();
        if (v11 != 0) {
            super.<init>(arg0, arg1, sn.Z);
            if (sm.f != 0) {
                v22 = sm.f.add(v11);
        }
        }
    }

    // native EA: 0x46ef401116e0  ((La/N9;La/N9;)V)
    // lift confidence: low
    public static void t(N9 arg0, N9 arg1) {
            long v11;
            long v22;

        v11 = new Im();
        if (v11 != 0) {
            super.<init>(arg0, arg1, sn.y);
            if (sm.f != 0) {
                v22 = sm.f.add(v11);
        }
        }
    }

    // native EA: 0x46ef401119c0  ((La/N9;La/N9;)V)
    // lift confidence: low
    public static void J(N9 arg0, N9 arg1) {
            long v11;
            long v22;

        v11 = new Im();
        if (v11 != 0) {
            super.<init>(arg0, arg1, sn.W);
            if (sm.f != 0) {
                v22 = sm.f.add(v11);
        }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40111ca0  (()V)
    // lift confidence: low
    private static void _697ee54525762989b9b60782567fbd5d() {
            long v4;

        v4 = new ConcurrentLinkedQueue();
        if (v4 != 0) {
            super.<init>();
            sm.f = v4;
        }
    }

}
