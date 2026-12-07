package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/pG
public class pG implements K8 {

    private String s; // Ljava/lang/String;
    private od E; // La/od;
    private String u; // Ljava/lang/String;
    private String v; // Ljava/lang/String;
    private String h; // Ljava/lang/String;
    private fW d; // La/fW;
    private SL R; // La/SL;
    private SL f; // La/SL;
    private SG F; // La/SG;
    private List o; // Ljava/util/List;
    private static String[] Z; // [Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap i; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static Object[] l; // [Ljava/lang/Object;
    private static String[] m; // [Ljava/lang/String;

    // native EA: 0x46ef3edb6380  ((La/SL;)La/pG;)
    // lift confidence: high
    public pG i(SL arg0) {
            return self.R = arg0;
    }

    // native EA: 0x46ef3edb6480  ((Ljava/lang/String;)La/pG;)
    // lift confidence: low
    public pG v(String arg0) {
            long v7;

        v7 = new SL();
        if (v7 != 0) {
            super.<init>(arg0);
            self.R = v7;
        }
            return self.R = v7;
    }

    // native EA: 0x46ef3edb6650  ((La/SL;)La/pG;)
    // lift confidence: high
    public pG j(SL arg0) {
            return self.f = arg0;
    }

    // native EA: 0x46ef3edb6750  ((Ljava/lang/String;)La/pG;)
    // lift confidence: low
    public pG D(String arg0) {
            long v7;

        v7 = new SL();
        if (v7 != 0) {
            super.<init>(arg0);
            self.f = v7;
        }
            return self.f = v7;
    }

    // native EA: 0x46ef3edb6920  ((Ljava/lang/String;Ljava/lang/String;)La/pG;)
    // lift confidence: low
    public pG C(String arg0, String arg1) {
        Object[] stack = new Object[256];
            long v11;
            long v18;

        v11 = new Vq();
        if (v11 != 0) {
            super.<init>(arg0, arg1, stack[2]);
            if (self.o != 0) {
                v18 = self.o.add(v11);
        }
        }
            return v18 = self.o.add(v11);
    }

    // native EA: 0x46ef3edb6bd0  ((Ljava/lang/String;Ljava/lang/String;Z)La/pG;)
    // lift confidence: low
    public pG y(String arg0, String arg1, boolean arg2) {
        Object[] stack = new Object[256];
            long v12;
            long v19;

        v12 = new Vq();
        if (v12 != 0) {
            super.<init>(arg0, arg1, stack[2]);
            if (self.o != 0) {
                v19 = self.o.add(v12);
        }
        }
            return v19 = self.o.add(v12);
    }

    // native EA: 0x46ef3edb6e90  ((La/fW;)La/pG;)
    // lift confidence: high
    public pG s(fW arg0) {
            return self.d = arg0;
    }

    // native EA: 0x46ef3edb6f90  ((Ljava/lang/String;Ljava/lang/String;)La/pG;)
    // lift confidence: low
    public pG L(String arg0, String arg1) {
            long v9;
            long v10;
            long v13;
            long v15;
            long v19;

        v9 = new fW();
        if (v9 != 0) {
            if (((int)(NativeSupport.raw(23620, v19))) != 0) {
            } else {
                v13 = NativeSupport.newString(0);
                v19 = v13.intern();
                v15 = NewGlobalRef(v19);
                v10 = sub_46EF4360ED20(env, 23620, v15);
            }
            if (v9 != 0) {
                super.<init>(arg0, v10, arg1);
                self.d = v9;
        }
        }
            return self.d = v9;
    }

    // native EA: 0x46ef3edb72e0  ((La/C0E;)V)
    // lift confidence: low
    public void f(C0E arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x5, CallStaticObjectMethodA x5, ExceptionCheck x286, ExceptionClear x183, ExceptionOccurred x95, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x96, NewGlobalRef x24, NewObjectArray x112, NewStringUTF x53, SetObjectArrayElement x260, SetObjectField x11, Throw x94, ThrowNew x24
        return;
    }

    // native EA: 0x46ef3edc9640  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
        // assembly fallback; JNI calls observed: AllocObject x2, CallStaticObjectMethodA x1, CallVoidMethodA x11, ExceptionCheck x409, ExceptionClear x74, ExceptionOccurred x148, GetObjectField x20, GetStaticLongField x1, GetStaticObjectField x72, IsInstanceOf x81, NewGlobalRef x35, NewObjectArray x139, NewStringUTF x70, PopLocalFrame x2, SetObjectArrayElement x393, Throw x21, ThrowNew x46
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ede12a0  (()Ljava/lang/String;)
    // lift confidence: high
    public String J() {
            return self.s;
    }

    // native EA: 0x46ef3ede13a0  (()La/od;)
    // lift confidence: high
    public od F() {
            return self.E;
    }

    // native EA: 0x46ef3ede14a0  (()Ljava/lang/String;)
    // lift confidence: high
    public String R() {
            return self.u;
    }

    // native EA: 0x46ef3ede15a0  (()Ljava/lang/String;)
    // lift confidence: high
    public String q() {
            return self.v;
    }

    // native EA: 0x46ef3ede16a0  (()Ljava/lang/String;)
    // lift confidence: high
    public String S() {
            return self.h;
    }

    // native EA: 0x46ef3ede17a0  (()La/fW;)
    // lift confidence: high
    public fW b() {
            return self.d;
    }

    // native EA: 0x46ef3ede18a0  (()La/SL;)
    // lift confidence: high
    public SL V() {
            return self.R;
    }

    // native EA: 0x46ef3ede19a0  (()La/SL;)
    // lift confidence: high
    public SL I() {
            return self.f;
    }

    // native EA: 0x46ef3ede1aa0  (()La/SG;)
    // lift confidence: high
    public SG s() {
            return self.F;
    }

    // native EA: 0x46ef3ede1ba0  (()Ljava/util/List;)
    // lift confidence: high
    public List k() {
            return self.o;
    }

    // native EA: 0x46ef3ede1ca0  ((Ljava/lang/String;)La/pG;)
    // lift confidence: high
    public pG V(String arg0) {
            return self.s = arg0;
    }

    // native EA: 0x46ef3ede1da0  ((La/od;)La/pG;)
    // lift confidence: high
    public pG r(od arg0) {
            return self.E = arg0;
    }

    // native EA: 0x46ef3ede1ea0  ((Ljava/lang/String;)La/pG;)
    // lift confidence: high
    public pG L(String arg0) {
            return self.u = arg0;
    }

    // native EA: 0x46ef3ede1fa0  ((Ljava/lang/String;)La/pG;)
    // lift confidence: high
    public pG z(String arg0) {
            return self.v = arg0;
    }

    // native EA: 0x46ef3ede20a0  ((Ljava/lang/String;)La/pG;)
    // lift confidence: high
    public pG H(String arg0) {
            return self.h = arg0;
    }

    // native EA: 0x46ef3ede21a0  ((La/SG;)La/pG;)
    // lift confidence: high
    public pG j(SG arg0) {
            return self.F = arg0;
    }

    // native EA: 0x46ef3ede22a0  ((Ljava/util/List;)La/pG;)
    // lift confidence: high
    public pG n(List arg0) {
            return self.o = arg0;
    }

    // native EA: 0x46ef3ede23a0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x11, ExceptionCheck x202, ExceptionClear x30, ExceptionOccurred x68, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x34, IsSameObject x1, NewGlobalRef x19, NewObjectArray x71, NewStringUTF x38, SetObjectArrayElement x211, Throw x7, ThrowNew x18
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3edee010  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean z(Object arg0) {
        if ((arg0 != 0) && (pG.class != 0)) {
            arg0 instanceof pG;
        }
            return arg0 instanceof pG;
    }

    // native EA: 0x46ef3edee070  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: ExceptionCheck x450, ExceptionClear x64, ExceptionOccurred x199, GetStaticLongField x1, GetStaticObjectField x116, IsInstanceOf x59, NewGlobalRef x46, NewObjectArray x177, NewStringUTF x92, SetObjectArrayElement x483, Throw x13, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef3ee0a140  (()Ljava/lang/String;)
    // lift confidence: low
    public String toString() {
            long v29;
            long v33;
            long v37;
            long v41;
            long v43;
            long v45;
            long v52;
            long v57;
            long v67;
            long v69;
            long v73;
            long v75;
            long v79;
            long v83;
            long v87;
            long v89;
            long v91;
            long v98;
            long v103;
            long v113;
            long v115;
            long v119;
            long v121;
            long v125;
            long v129;
            long v133;
            long v135;
            long v137;
            long v144;
            long v149;
            long v159;
            long v161;
            long v165;
            long v167;
            long v171;
            long v175;
            long v179;
            long v181;
            long v183;
            long v190;
            long v195;
            long v205;
            long v207;
            long v211;
            long v213;
            long v217;
            long v221;
            long v225;
            long v227;
            long v229;
            long v236;
            long v241;
            long v251;
            long v253;
            long v257;
            long v259;
            long v263;
            long v267;
            long v271;
            long v274;
            long v276;
            long v281;
            long v286;
            long v296;
            long v298;
            long v304;
            long v306;
            long v308;
            long v315;
            long v320;
            long v330;
            long v332;
            long v336;
            long v338;
            long v342;
            long v346;
            long v350;
            long v352;
            long v354;
            long v361;
            long v366;
            long v376;
            long v378;
            long v382;
            long v384;
            long v388;
            long v392;
            long v396;
            long v398;
            long v400;
            long v407;
            long v412;
            long v422;
            long v424;
            long v428;
            long v430;
            long v434;
            long v438;
            long v442;
            long v444;
            long v446;
            long v453;
            long v458;
            long v468;
            long v470;
            long v474;
            long v476;
            long v480;
            long v484;
            long v488;
            long v489;
            long v490;
            long v492;
            long v494;
            long v497;
            long v507;
            long v514;
            long v516;
            long v519;
            long v523;
            long v525;
            long v529;
            long v553;
            long v555;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v567;
            long v568;
            long v569;
            long v570;
            long v571;
            long v572;
            long v573;
            long v574;
            long v575;
            long v576;
            long v578;
            long v579;

        if (self == 0) {
            // goto LABEL_266;
        }
        v557 = self.J();
        if (self == 0) {
            // goto LABEL_266;
        }
        v558 = self.F();
        v558 = String.valueOf(v558);
        if (self == 0) {
            // goto LABEL_266;
        }
        v559 = self.R();
        if (self == 0) {
            // goto LABEL_266;
        }
        v560 = self.q();
        if (self == 0) {
            // goto LABEL_266;
        }
        v561 = self.S();
        if (self == 0) {
            // goto LABEL_266;
        }
        v562 = self.b();
        v562 = String.valueOf(v562);
        if (self == 0) {
            // goto LABEL_266;
        }
        v563 = self.V();
        v563 = String.valueOf(v563);
        if (self == 0) {
            // goto LABEL_266;
        }
        v564 = self.I();
        v564 = String.valueOf(v564);
        if (self == 0) {
            // goto LABEL_266;
        }
        v565 = self.s();
        v565 = String.valueOf(v565);
        if (self != 0) {
            v566 = self.k();
            v566 = String.valueOf(v566);
            v557 = 2757;
            v555 = pG.a ^ 0x7B0ABECECA72;
            v559 = pG.a ^ 0x7B0ABECECA72;
            v558 = pG.a ^ 0x21D371D746BE2FB6;
            if (((int)(NativeSupport.raw(23792, v553))) == 0) {
                v274 = Object.lookup();
                return null;
                v276 = new Class[3];
                v276[0] = MethodHandles.Lookup.class;
                v276[1] = String.class;
                v276[2] = MethodType.class;
                v281 = MethodType.methodType();
                return null;
                v274.findStatic();
                v286 = new Class[2];
                v286[0] = Integer.TYPE;
                v286[1] = Long.TYPE;
                v296 = MethodType.methodType();
                v298 = new Object[3];
                v298[0] = v274;
                v298[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v298[2] = v296;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v304 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23792, v304);
            }
            v29 = new Object[2];
            v33 = Integer.valueOf();
            v29[0] = v33;
            v37 = Long.valueOf();
            v29[1] = v37;
            v41 = InternalUtil.invokeSpread();
            v559 = 17924;
            v560 = pG.a ^ 0x127A3EC861BE37F;
            if (((int)(NativeSupport.raw(23794, v553))) == 0) {
                v43 = Object.lookup();
                return null;
                v45 = new Class[3];
                v45[0] = MethodHandles.Lookup.class;
                v45[1] = String.class;
                v45[2] = MethodType.class;
                v52 = MethodType.methodType();
                return null;
                v579 = v43.findStatic();
                return null;
                v57 = new Class[2];
                v57[0] = Integer.TYPE;
                v57[1] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v43;
                v69[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v69[2] = v67;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v73 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23794, v73);
            }
            v75 = new Object[2];
            v79 = Integer.valueOf();
            v75[0] = v79;
            v83 = Long.valueOf();
            v75[1] = v83;
            v87 = InternalUtil.invokeSpread();
            v561 = 13082;
            v562 = pG.a ^ 0x6F0CE18DFBAB9663;
            if (((int)(NativeSupport.raw(23796, v553))) == 0) {
                v89 = Object.lookup();
                return null;
                v91 = new Class[3];
                v91[0] = MethodHandles.Lookup.class;
                v91[1] = String.class;
                v91[2] = MethodType.class;
                v98 = MethodType.methodType();
                return null;
                v89.findStatic();
                return null;
                v103 = new Class[2];
                v103[0] = Integer.TYPE;
                v103[1] = Long.TYPE;
                v113 = MethodType.methodType();
                v115 = new Object[3];
                v115[0] = v89;
                v115[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v115[2] = v113;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v119 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23796, v119);
            }
            v121 = new Object[2];
            v125 = Integer.valueOf();
            v121[0] = v125;
            v129 = Long.valueOf();
            v121[1] = v129;
            v133 = InternalUtil.invokeSpread();
            v563 = 28723;
            v564 = pG.a ^ 0x442D80FA595BD549;
            if (((int)(NativeSupport.raw(23799, v553))) == 0) {
                v135 = Object.lookup();
                return null;
                v137 = new Class[3];
                v137[0] = MethodHandles.Lookup.class;
                v137[1] = String.class;
                v137[2] = MethodType.class;
                v144 = MethodType.methodType();
                return null;
                v135.findStatic();
                return null;
                v149 = new Class[2];
                v149[0] = Integer.TYPE;
                v149[1] = Long.TYPE;
                v159 = MethodType.methodType();
                v161 = new Object[3];
                v161[0] = v135;
                v161[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v161[2] = v159;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v165 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23799, v165);
            }
            v167 = new Object[2];
            v171 = Integer.valueOf();
            v167[0] = v171;
            v175 = Long.valueOf();
            v167[1] = v175;
            v179 = InternalUtil.invokeSpread();
            v565 = 18445;
            v566 = pG.a ^ 0x18762D41E5BD6D7F;
            if (((int)(NativeSupport.raw(23800, v553))) == 0) {
                v181 = Object.lookup();
                return null;
                v183 = new Class[3];
                v183[0] = MethodHandles.Lookup.class;
                v183[1] = String.class;
                v183[2] = MethodType.class;
                v190 = MethodType.methodType();
                return null;
                v181.findStatic();
                return null;
                v195 = new Class[2];
                v195[0] = Integer.TYPE;
                v195[1] = Long.TYPE;
                v205 = MethodType.methodType();
                v207 = new Object[3];
                v207[0] = v181;
                v207[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v207[2] = v205;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v211 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23800, v211);
            }
            v213 = new Object[2];
            v217 = Integer.valueOf();
            v213[0] = v217;
            v221 = Long.valueOf();
            v213[1] = v221;
            v225 = InternalUtil.invokeSpread();
            v567 = 14368;
            v568 = pG.a ^ 0x18F0612C3BAB1D5F;
            if (((int)(NativeSupport.raw(23801, v553))) == 0) {
                v227 = Object.lookup();
                return null;
                v229 = new Class[3];
                v229[0] = MethodHandles.Lookup.class;
                v229[1] = String.class;
                v229[2] = MethodType.class;
                v236 = MethodType.methodType();
                return null;
                v227.findStatic();
                return null;
                v241 = new Class[2];
                v241[0] = Integer.TYPE;
                v241[1] = Long.TYPE;
                v251 = MethodType.methodType();
                v253 = new Object[3];
                v253[0] = v227;
                v253[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v253[2] = v251;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v257 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23801, v257);
            }
            v259 = new Object[2];
            v263 = Integer.valueOf();
            v259[0] = v263;
            v267 = Long.valueOf();
            v259[1] = v267;
            v271 = InternalUtil.invokeSpread();
            v569 = 9270;
            v570 = pG.a ^ 0x6375FE298716814E;
            if (((int)(NativeSupport.raw(23803, v553))) == 0) {
                v306 = Object.lookup();
                return null;
                v308 = new Class[3];
                v308[0] = MethodHandles.Lookup.class;
                v308[1] = String.class;
                v308[2] = MethodType.class;
                v315 = MethodType.methodType();
                return null;
                v306.findStatic();
                return null;
                v320 = new Class[2];
                v320[0] = Integer.TYPE;
                v320[1] = Long.TYPE;
                v330 = MethodType.methodType();
                v332 = new Object[3];
                v332[0] = v306;
                v332[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v332[2] = v330;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v336 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23803, v336);
            }
            v338 = new Object[2];
            v342 = Integer.valueOf();
            v338[0] = v342;
            v346 = Long.valueOf();
            v338[1] = v346;
            v350 = InternalUtil.invokeSpread();
            v571 = 3661;
            v572 = pG.a ^ 0x391C7E83045CAB31;
            if (((int)(NativeSupport.raw(23805, v553))) == 0) {
                v352 = Object.lookup();
                return null;
                v354 = new Class[3];
                v354[0] = MethodHandles.Lookup.class;
                v354[1] = String.class;
                v354[2] = MethodType.class;
                v361 = MethodType.methodType();
                return null;
                v352.findStatic();
                return null;
                v366 = new Class[2];
                v366[0] = Integer.TYPE;
                v366[1] = Long.TYPE;
                v376 = MethodType.methodType();
                v378 = new Object[3];
                v378[0] = v352;
                v378[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v378[2] = v376;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v382 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23805, v382);
            }
            v384 = new Object[2];
            v388 = Integer.valueOf();
            v384[0] = v388;
            v392 = Long.valueOf();
            v384[1] = v392;
            v396 = InternalUtil.invokeSpread();
            v573 = 31582;
            v574 = pG.a ^ 0x56C268B31F62DE38;
            if (((int)(NativeSupport.raw(23806, v553))) == 0) {
                v398 = Object.lookup();
                return null;
                v400 = new Class[3];
                v400[0] = MethodHandles.Lookup.class;
                v400[1] = String.class;
                v400[2] = MethodType.class;
                v407 = MethodType.methodType();
                return null;
                v398.findStatic();
                return null;
                v412 = new Class[2];
                v412[0] = Integer.TYPE;
                v412[1] = Long.TYPE;
                v422 = MethodType.methodType();
                v424 = new Object[3];
                v424[0] = v398;
                v424[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v424[2] = v422;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v428 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23806, v428);
            }
            v430 = new Object[2];
            v434 = Integer.valueOf();
            v430[0] = v434;
            v438 = Long.valueOf();
            v430[1] = v438;
            v442 = InternalUtil.invokeSpread();
            v575 = 1936;
            v576 = pG.a ^ 0x721925A5029422E5;
            if (((int)(NativeSupport.raw(23808, v553))) == 0) {
                v444 = Object.lookup();
                return null;
                v446 = new Class[3];
                v446[0] = MethodHandles.Lookup.class;
                v446[1] = String.class;
                v446[2] = MethodType.class;
                v453 = MethodType.methodType();
                return null;
                v444.findStatic();
                return null;
                v458 = new Class[2];
                v458[0] = Integer.TYPE;
                v458[1] = Long.TYPE;
                v468 = MethodType.methodType();
                v470 = new Object[3];
                v470[0] = v444;
                v470[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v470[2] = v468;
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v474 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23808, v474);
            }
            v476 = new Object[2];
            v480 = Integer.valueOf();
            v476[0] = v480;
            v484 = Long.valueOf();
            v476[1] = v484;
            v488 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(23811, v578))) != 0) {
            } else {
                __rdtsc();
                v490 = NativeSupport.newString(&41);
                v578 = v490.intern();
                v492 = NewGlobalRef(v578);
                v489 = sub_46EF4360ED20(env, 23811, v492);
            }
            if (((int)(NativeSupport.raw(23812, v553))) == 0) {
                v494 = Object.lookup();
                return null;
                v497 = new Class[5];
                v497[0] = MethodHandles.Lookup.class;
                v497[1] = String.class;
                v497[2] = MethodType.class;
                v497[3] = String.class;
                v497[4] = Object[].class;
                v507 = MethodType.methodType();
                return null;
                v494.findStatic();
                v514 = new Class[21];
                v514[0] = String.class;
                v514[1] = String.class;
                v514[2] = String.class;
                v514[3] = String.class;
                v514[4] = String.class;
                v514[5] = String.class;
                v514[6] = String.class;
                v514[7] = String.class;
                v514[8] = String.class;
                v514[9] = String.class;
                v514[10] = String.class;
                v514[11] = String.class;
                v514[12] = String.class;
                v514[13] = String.class;
                v514[14] = String.class;
                v514[15] = String.class;
                v514[16] = String.class;
                v514[17] = String.class;
                v514[18] = String.class;
                v514[19] = String.class;
                v514[20] = String.class;
                v516 = MethodType.methodType();
                v519 = new Object[4];
                v519[0] = v494;
                v519[1] = "makeConcatWithConstants";
                v519[2] = v516;
                v519[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v553 = InternalUtil.invokeMethodHandle();
                v553 = InternalUtil.spreadOf();
                v523 = NewGlobalRef(v553);
                v553 = sub_46EF4360ED20(env, 23812, v523);
            }
            v525 = new Object[21];
            v525[0] = v41;
            v525[1] = v557;
            v525[2] = v87;
            v525[3] = v558;
            v525[4] = v133;
            v525[5] = v559;
            v525[6] = v179;
            v525[7] = v560;
            v525[8] = v225;
            v525[9] = v561;
            v525[10] = v271;
            v525[11] = v562;
            v525[12] = v350;
            v525[13] = v563;
            v525[14] = v396;
            v525[15] = v564;
            v525[16] = v442;
            v525[17] = v565;
            v525[18] = v488;
            v525[19] = v566;
            v525[20] = v489;
            v529 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_266:
        }
    }

    public pG() {
        // non-native constructor; body in original jar
    }

    public static void l(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3ee11010  (()[Ljava/lang/String;)
    // lift confidence: high
    public static String[] c() {
            return pG.Z;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ee110b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ee110c0  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String a(byte[] arg0) {
            long v7;
            int v8;
            int v9;
            int v12;
            long v14;
            long v17;
            int v19;
            long v20;
            int v21;
            long v23;
            long v24;
            Object v25;
            long v28;
            int v29;
            String v33;
            long v41;
            int v47;
            String v48;
            String v50;
            Object v52;
            Object v53;
            long v54;
            long v55;
            byte v56;
            Object[] v57 = new Object[11];
            int v64;
            long v70;
            long v71;
            long v72;

        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v70 = arg0.length;
        if (arg0.length >= 0) {
            v7 = new char[(int)arg0.length];
            if (v7 == 0) {
                // goto LABEL_51;
            }
            v70 = 0;
            v71 = arg0.length;
            if (arg0.length > 0) {
                v64 = arg0.length - 2;
                while (1) {
                    v70 = 255;
                    v72 = 0;
                    if (arg0 == 0) {
                        // goto LABEL_48;
                    }
                    if ((((int)v72) >= arg0.length) || (((int)v72) < 0)) {
                        // goto LABEL_54;
                    }
                    v14 = GetPrimitiveArrayCritical(arg0, 0);
                    v71 = *(v14 + ((int)v72));
                    ReleasePrimitiveArrayCritical(arg0, v14, 2);
                    v70 = v70 v71;
                    if (((int)v70) <= 191) {
                        break;
                    }
                    if (((int)v70) <= 223) {
                        v71 = ++v9;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v28 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v28 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v28, 2);
                        v29 = ((v70 & 0x1F) << 6) | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v29;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // label LABEL_54:
                            // goto LABEL_49;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // goto LABEL_32;
                    }
                    v70 = 0;
                    v72 = 2;
                    v71 = v64;
                    if (0 < v64) {
                        v71 = 0 + 1;
                        if (((int)v71) >= arg0.length) {
                            // goto LABEL_54;
                        }
                        if (((int)v71) < 0) {
                            // goto LABEL_54;
                        }
                        v17 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v17 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v17, 2);
                        v72 = 6;
                        v71 = 2;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v19 = ((v70 & 0x3F) << 6) | ((int)(v70 << 12));
                        v20 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v20 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v20, 2);
                        v21 = v19 | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v21;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // label LABEL_32:
                        NativeSupport.raw(a1, v7, v23, 1, v25);
                    }
                    if (0 < 0xFF) {
                        ++v8;
        }
                    v70 = 2 + 1;
                    v71 = arg0.length;
                    ++v9;
                    if ((2 + 1) >= arg0.length) {
                        // goto LABEL_41;
                    }
                }
                v71 = 0;
                v72 = v70;
                if (v7 == 0) {
                    // goto LABEL_48;
                }
                v23 = (int)v71;
                if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                    // goto LABEL_54;
                }
                ++v12;
                v24 = env;
                v25 = v72;
                // goto LABEL_32;
            }
            // label LABEL_41:
            if (String.class == 0) {
                // goto LABEL_51;
            }
            v41 = new String();
            // label LABEL_51:
            if (0 == 0) {
                return null;
            }
            // goto LABEL_52;
            if (v71 != 0) {
                super.method(v72);
                if (0 != 0) {
                    PopLocalFrame(v41);
                }
                return null;
                // goto LABEL_51;
            }
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        if (NegativeArraySizeException.class == 0) {
            // goto LABEL_51;
        }
        if (arg0.length < 0) {
            v47 = -arg0.length;
            v48 = v56;
            do {
                *v48 = (v47 - (10 * 0xA)) | 0x30;
                v50 = --v48;
            } while (v47 > 9);
            *v50 = 45;
        } else {
            do {
                *(--v33) = (arg0.length - (10 * 0xA)) | 0x30;
            } while (arg0.length > 9);
        }
        if ((stack) == (stack)) {
            *((&0) + 1) = 15;
            LOBYTE(0) = 0;
            v53 = &0;
        } else {
            v52 = &0;
            sub_46EF43749FB0(&0, stack, (stack) - (stack));
            if ((*((&0) + 1)) >= 0x10) {
            }
        }
        if ((*((&0) + 1)) >= 0x10) {
            if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                v55 = (*((&0) + 1)) + 1;
            } else {
                v54 = *(0 - 8);
                if (((long)((0 - 8) - v54)) >= 0x20) {
                    sub_46EF43B3873C(0, 0, 0, 0);
                    __debugbreak();
                }
                v55 = (*((&0) + 1)) + 40;
            }
            NativeSupport.raw(v54, v55);
        }
        0 = 0;
        *((&0) + 1) = 15;
        LOBYTE(0) = 0;
        if (0 != 0) {
            // label LABEL_52:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ee11850  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5A12;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (pG.class == 0) {
            // goto LABEL_186;
        }
        if (pG.c == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (pG.c == 0) {
            // goto LABEL_183;
        }
        v129 = pG.c.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (pG.class == 0) {
            // goto LABEL_23;
        }
        if (pG.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (pG.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, pG.class, pG.e);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(23829, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 23829, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(23831, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 23831, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, pG.class, pG.e);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (pG.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= pG.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(23839, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 23839, v112);
                                    }
                                    if (pG.b[0] == 0) {
                                        break;
                                    }
                                    v129 = pG.b[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = pG.a(v129);
                                    if (pG.c == 0) {
                                        break;
                                    }
                                    v129 = pG.c.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(23834, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x470070002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 23834, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ee13580  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
            long v10;

        if ((arg0 != arg3) || (arg1 != arg4)) {
            v10 = new IllegalArgumentException();
            if (v10 != 0) {
                super.<init>();
                Throw(v10);
            }
        }
            return Throw(v10);
    }

    // native EA: 0x46ef3ee13650  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = pG.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef3ee14190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (pG.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (pG.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(23835, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 23835, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(23837, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 23837, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(23838, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 23838, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, pG.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ee15340  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
            int v6;
            long v9;
            byte v17;
            long v20;
            long v25;
            long v27;
            long v29;
            long v31;
            long v40;
            long v42;
            long v47;
            long v49;
            long v51;
            long v53;
            long v72;
            long v73;
            byte v87;
            long v93;
            long v95;
            long v97;
            long v99;
            long v112;
            long v114;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v130;
            long v137;
            long v141;
            long v144;
            long v148;
            long v149;
            long v150;
            long v153;
            long v155;
            long v158;
            long v159;
            long v160;
            long v161;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4BD7;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (pG.i == 0) {
            // goto LABEL_206;
        }
        v158 = pG.i.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v25);
        v160 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v27);
        v160 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v29);
        v160 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v31);
        v160 = 7;
        v161 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v161 = (byte)arg1;
        if ((((int)v160) >= v20.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v159 = v6;
        if (pG.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= pG.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(pG.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(pG.g, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v47 = (int)(v158 >>> 32);
        v47 = SBYTE4(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v47);
        v160 = 4;
        v49 = v158 >> 24;
        v49 = SBYTE3(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v49);
        v160 = 5;
        v51 = v158 >> 16;
        v51 = SBYTE2(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v51);
        v160 = 6;
        v53 = v158 >> 8;
        v53 = SBYTE1(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v53);
        v160 = 7;
        v161 = (int)(((int)(v158 >>> 32)) >>> 32);
        v161 = (byte)v158;
        if ((((int)v160) >= v42.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v158 = Thread.currentThread();
        if (v158 == 0) {
            // goto LABEL_206;
        }
        v158 = v158.threadId();
        v158 = Long.valueOf(v158);
        if (pG.j == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = pG.j.get(v158);
        if ((v158 instanceof Object[]) == 0) {
            // goto LABEL_131;
        }
        if (v158 == 0) {
            v158 = 3;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v112 = new Object[(int)v158];
            if (v112 == 0) {
                // goto LABEL_185;
            }
            v159 = 0;
            if (((int)(NativeSupport.raw(23841, v183))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v180 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v183 = v180.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v119 = NewGlobalRef(v183);
                v114 = sub_46EF4360ED20(a1, 23841, v119);
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_188;
            }
            v160 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v114);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 1;
            if (((int)(NativeSupport.raw(23842, v182))) != 0) {
            } else {
                __rdtsc();
                v123 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v182 = v123.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v125 = NewGlobalRef(v182);
                v122 = sub_46EF4360ED20(a1, 23842, v125);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_188:
                v141 = NativeSupport.raw(a1);
                // label LABEL_189:
                v144 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v141, Exception.class)) != 0) {
                        v148 = new RuntimeException();
                        if (v148 == 0) {
                            return 0;
                        }
                        if (((int)(NativeSupport.raw(23845, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x470070002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 23845, v155);
                        }
                        if (v148 == 0) {
                            // goto LABEL_206;
                        }
                        super.<init>(v149);
                        v150 = env;
                        // label LABEL_197:
                        NativeSupport.raw(a1, v148);
                        return 0;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v150 = env;
                // goto LABEL_197;
            }
            v160 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v149);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v148 == 0) {
                // goto LABEL_182;
            }
            v148[(int)v148] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_187:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v130 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v130 == 0) {
                // goto LABEL_185;
            }
            // goto LABEL_185;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (self. >= init>) {
                // goto LABEL_185;
            }
            if (v130 == 0) {
                // goto LABEL_182;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (pG.class == 0) {
                // goto LABEL_185;
            }
            if (pG.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (pG.j == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, pG.class, pG.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (Map.class == 0) {
                // goto LABEL_185;
            }
            if (self.put == 0) {
                // goto LABEL_185;
            }
            if (v158 == 0) {
                // goto LABEL_182;
            }
            v158 = v158.put(v158);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_187;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (self. >= init>) {
            // goto LABEL_185;
        }
        if (v73 == 0) {
            // goto LABEL_182;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 1;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if ((v158 instanceof SecretKeyFactory) == 0) {
            // label LABEL_138:
            // label LABEL_140:
            // goto LABEL_183;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // label LABEL_182:
            // label LABEL_183:
            v137 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_185;
            // goto LABEL_186;
        }
        v158 = v158.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 0;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (Cipher.class == 0) {
            // label LABEL_185:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
        }
        if ((v158 instanceof Cipher) == 0) {
            // goto LABEL_138;
        }
        v159 = 2;
        if ((((int)2) >= v112.length) || (((int)2) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v112[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_140;
        }
        if (Cipher.class == 0) {
            // goto LABEL_185;
        }
        if (self.init == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158.init(v159);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        if (self.doFinal == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158 = v158.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 4;
        if (v158 == 0) {
            // goto LABEL_206;
        }
        if (((int)v159) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v159) < 0) {
            // goto LABEL_129;
        }
        v93 = GetPrimitiveArrayCritical(v158, 0);
        v158 = *(v93 + ((int)v159));
        ReleasePrimitiveArrayCritical(v158, v93, 2);
        v158 = ((int)v158) << 24;
        v160 = 5;
        if (((int)v160) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        v95 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v95 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v95, 2);
        v158 = (((int)v159) << 16) | v158;
        v160 = 6;
        if ((((((int)v160) >= v158.length) || (((int)v160) < 0)) || (v97 = GetPrimitiveArrayCritical(v158, 0), v159 = *(v97 + ((int)v160)), ReleasePrimitiveArrayCritical(v158, v97, 2), v158 = ((int)(((int)v159) << 8)) | ((int)v158), , v160 = 7, , ((int)v160) >= v158.length)) || (((int)v160) < 0)) {
            // label LABEL_129:
            // goto LABEL_207;
        }
        v99 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v99 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v99, 2);
        v160 = 255;
        v159 = (int)v159;
        v158 = ((int)v159) | ((int)v158);
        v158 = Integer.valueOf(v158);
        if (pG.i == 0) {
            // goto LABEL_206;
        }
        v158 = pG.i.putIfAbsent(v9);
        if (v158 == 0) {
        }
        // label LABEL_13:
        v17 = v158 instanceof Integer;
        if (v17 == 0) {
            // label LABEL_131:
            // goto LABEL_207;
        }
        if (v158 != 0) {
            v158 = v158.intValue();
            return 0;
        }
        // goto LABEL_206;
    }

    // native EA: 0x46ef3ee17620  ((IJIIJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1, int arg2, int arg3, long arg4) {
            long v10;

        if ((arg0 != arg3) || (arg1 != arg4)) {
            v10 = new IllegalArgumentException();
            if (v10 != 0) {
                super.<init>();
                Throw(v10);
            }
        }
            return Throw(v10);
    }

    // native EA: 0x46ef3ee176f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v32;
            long v38;
            long v52;
            long v54;
            long v70;
            long v73;
            long v74;
            long v76;

        v74 = 0;
        if (arg3 == 0) {
            // goto LABEL_55;
        }
        if (arg3.length <= 0) {
            // goto LABEL_56;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_57:
            // label LABEL_58:
            return 0;
        }
        if (arg3[0] == 0) {
            // label LABEL_55:
            // goto LABEL_58;
        }
        v73 = arg3[0].intValue();
        v74 = 1;
        if ((((int)v74) >= arg3.length) || (((int)v74) < 0)) {
            // label LABEL_56:
            // goto LABEL_58;
        }
        v73 = arg3[v74];
        v16 = v73 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_57;
        }
        if (v73 == 0) {
            // goto LABEL_55;
        }
        v73 = v73.longValue();
        v73 = v73;
        v73 = pG.b(v73);
        v32 = new Class[5];
        v32[0] = Integer.TYPE;
        v38 = env;
        NativeSupport.raw(a1, v32, 1, Long.TYPE);
        v32[2] = Integer.TYPE;
        v32[3] = Integer.TYPE;
        v32[4] = Long.TYPE;
        v70 = (int)(((int)(v32 >>> 32)) >>> 32);
        v52 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v54 = new Object[(int)v76];
        if (v54 != 0) {
            v54[0] = Integer.valueOf(v73);
            v54[1] = Long.valueOf(v73);
            v54[2] = Integer.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3ee182f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v14;
            long v16;
            long v18;
            long v21;
            long v23;
            long v24;
            long v26;
            long v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v38;
            long v41;
            long v44;
            long v46;
            long v48;
            long v51;
            long v60;
            long v63;
            long v65;
            long v67;
            long v71;
            long v79;
            long v81;
            long v83;
            long v84;
            long v86;
            long v88;
            long v92;
            long v93;
            long v94;
            long v98;
            long v99;
            long v100;
            Object[] v112 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_63:
            return null;
        }
        super.<init>(arg2);
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        v21 = env;
        if (TYPE == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_21;
        }
        NativeSupport.raw(a1, v18, TYPE);
        v23 = env;
        if (Class.class == 0) {
            v35 = NativeSupport.raw(a1);
            // label LABEL_21:
            v38 = env;
            if (Exception.class == 0) {
                // goto LABEL_102;
            }
            // goto LABEL_22;
        }
        v24 = NativeSupport.raw(a1, 4, Class.class, 0);
        v26 = env;
        NativeSupport.raw(a1, v24, 0, MethodHandles.Lookup.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 1, MutableCallSite.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 2, String.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v33 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v67 = env;
        if (pG.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
        v92 = v16.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        if (arg2 == 0) {
            // goto LABEL_111;
        }
        v94 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v92 == 0) {
            // label LABEL_111:
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
            v34 = NativeSupport.raw(a1);
            // label LABEL_99:
            v38 = env;
            if ((NativeSupport.raw(a1, v34, Exception.class)) != 0) {
                // goto LABEL_24;
            }
            // label LABEL_103:
            v60 = env;
            // label LABEL_104:
            NativeSupport.raw(a1, v34);
            return null;
            // label LABEL_102:
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v92 = v92.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v93 = 0;
        v94 = 3;
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v71 = new Object[(int)v94];
        if (v71 == 0) {
            // goto LABEL_19;
        }
        v71[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, insertArguments, v92);
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_99;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v92);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_19;
        }
        if (self.setTarget == 0) {
            // goto LABEL_19;
        }
        if (v34 != 0) {
            v34.setTarget(v92);
            return null;
            // goto LABEL_19;
        }
        // goto LABEL_111;
        v34 = NativeSupport.raw(a1);
        // goto LABEL_99;
        v36 = NativeSupport.raw(a1);
        v38 = env;
        if (Exception.class == 0) {
            // goto LABEL_102;
        }
        // label LABEL_22:
        if ((NativeSupport.raw(a1, v36, Exception.class)) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_24:
        v41 = new RuntimeException();
        if (v41 == 0) {
            return null;
        }
        v44 = new StringBuilder();
        if (v44 == 0) {
            return null;
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(23844, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 23844, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(23846, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 23846, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(23848, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 23848, v86);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v51);
        if (arg2 == 0) {
            // goto LABEL_63;
        }
        v94 = arg2.toString();
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v94);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.toString();
        if (v41 != 0) {
            super.<init>(v93, v14, v88, v33);
            v60 = env;
            // goto LABEL_104;
        }
        // goto LABEL_63;
    }

    // native EA: 0x46ef3ee19560  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
            long v5;
            int v6;
            long v16;
            int v19;
            int v22;
            byte v26;
            int v32;
            int v33;
            int v38;
            long v40;
            long v41;
            long v50;
            long v55;
            int v57;
            int v62;
            int v63;
            int v64;

        v5 = arg0 ^ (arg1 | (arg1 << 48));
        v6 = v5 >> 46;
        if (pG.class == 0) {
            // goto LABEL_138;
        }
        if (pG.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pG.m == 0) {
            // goto LABEL_135;
        }
        if (v6 >= pG.m.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (pG.m[0] != 0) {
            // goto LABEL_7;
        }
        if (pG.class == 0) {
            // goto LABEL_138;
        }
        if (pG.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pG.l == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= pG.l.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((pG.l[0] != 0) && ((pG.l[0] instanceof String) != 0)) {
            switch ((v5 >> 42) & 0x3F) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 0xA:
                    break;
                case 0xB:
                    break;
                case 0xC:
                    break;
                case 0xD:
                    break;
                case 0xE:
                    break;
                case 0xF:
                    break;
                case 0x10:
                    break;
                case 0x11:
                    break;
                case 0x12:
                    break;
                case 0x13:
                    break;
                case 0x14:
                    break;
                case 0x15:
                    break;
                case 0x16:
                    break;
                case 0x17:
                    break;
                case 0x18:
                    break;
                case 0x19:
                    break;
                case 0x1A:
                    break;
                case 0x1B:
                    break;
                case 0x1C:
                    break;
                case 0x1D:
                    break;
                case 0x1E:
                    break;
                case 0x1F:
                    break;
                case 0x20:
                    break;
                case 0x21:
                    break;
                case 0x22:
                    break;
                case 0x23:
                    break;
                case 0x24:
                    break;
                case 0x25:
                    break;
                case 0x26:
                    break;
                case 0x27:
                    break;
                case 0x28:
                    break;
                case 0x29:
                    break;
                case 0x2A:
                    break;
                case 0x2B:
                    break;
                case 0x2C:
                    break;
                case 0x2D:
                    break;
                case 0x2E:
                    break;
                case 0x2F:
                    break;
                case 0x30:
                    break;
                case 0x31:
                    break;
                case 0x32:
                    break;
                case 0x33:
                    break;
                case 0x34:
                    break;
                case 0x35:
                    break;
                case 0x36:
                    break;
                case 0x37:
                    break;
                case 0x38:
                    break;
                case 0x39:
                    break;
                case 0x3A:
                    break;
                case 0x3B:
                    break;
                case 0x3C:
                    break;
                case 0x3D:
                    break;
                case 0x3E:
                    break;
                case 0x3F:
                    break;
                default:
                    abort();
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_135;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_122;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = pG.l[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (pG.l[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = pG.l[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_135;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_135;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_138;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_138;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_135;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_122;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_125;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_135;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                if (0 < 0) {
                                    // goto LABEL_122;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_125;
                                }
                            }
                        }
                        // label LABEL_125:
                        if (pG.class == 0) {
                            break;
                        }
                        if (pG.m == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        v50 = new String();
                        if (v50 == 0) {
                            break;
                        }
                        if (self. >= init>) {
                            break;
                        }
                        super.<init>(v55);
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (pG.m == 0) {
                            // goto LABEL_135;
                        }
                        pG.m[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_138:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_139;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_139:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef3ee1a420  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v54;
            long v56;
            long v57;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v66;
            long v68;
            long v69;
            long v71;
            long v72;
            long v74;
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            Object[] v134 = new Object[4];
            Object[] v137 = new Object[4];
            Object[] v140 = new Object[3];
            Object[] v142 = new Object[4];
            Object[] v144 = new Object[4];
            Object[] v146 = new Object[5];
            Object[] v149 = new Object[8];
            Object[] v162 = new Object[4];
            Object[] v163 = new Object[8];
            Object[] v165 = new Object[8];
            Object[] v167 = new Object[6];
            Object[] v168 = new Object[11];

        if (((int)(NativeSupport.raw(23849, v112))) != 0) {
            if (pG.l == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x30048004D0056);
            v112 = v38.intern();
            v40 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 23849, v40);
            if (pG.l == 0) {
                // goto LABEL_65;
            }
        }
        pG.l[0] = v112;
        if (((int)(NativeSupport.raw(23851, v111))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v111 = v42.intern();
            v44 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 23851, v44);
        }
        pG.l[1] = v111;
        if (((int)(NativeSupport.raw(23852, v110))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v110 = v45.intern();
            v47 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 23852, v47);
        }
        pG.l[2] = v110;
        pG.l[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(23853, v109))) != 0) {
            if (pG.m == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v109 = v48.intern();
            v50 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 23853, v50);
            if (pG.m == 0) {
                // goto LABEL_65;
            }
        }
        pG.m[3] = v109;
        if (((int)(NativeSupport.raw(23855, v108))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x54004B00160040);
            v108 = v51.intern();
            v53 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 23855, v53);
        }
        pG.l[4] = v108;
        pG.l[5] = Integer.TYPE;
        if (((int)(NativeSupport.raw(23856, v107))) != 0) {
            if (pG.m == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v107 = v54.intern();
            v56 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 23856, v56);
            if (pG.m == 0) {
                // goto LABEL_65;
            }
        }
        pG.m[5] = v107;
        if (((int)(NativeSupport.raw(23857, v106))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x4C00790006006E);
            v106 = v57.intern();
            v59 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 23857, v59);
        }
        pG.l[6] = v106;
        pG.l[7] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(23859, v105))) != 0) {
            if (pG.m != 0) {
                // goto LABEL_49;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v105 = v60.intern();
            v62 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 23859, v62);
            if (pG.m != 0) {
                // label LABEL_49:
                pG.m[7] = v105;
                if (((int)(NativeSupport.raw(23860, v104))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x3C00070037003B);
                    v104 = v63.intern();
                    v65 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 23860, v65);
                }
                pG.l[8] = v104;
                if (((int)(NativeSupport.raw(23862, v103))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v103 = v66.intern();
                    v68 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 23862, v68);
                }
                pG.l[9] = v103;
                if (((int)(NativeSupport.raw(23863, v102))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v102 = v69.intern();
                    v71 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 23863, v71);
                }
                pG.l[10] = v102;
                if (((int)(NativeSupport.raw(23864, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v101 = v72.intern();
                    v74 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 23864, v74);
                }
                pG.l[11] = v101;
                if (((int)(NativeSupport.raw(23866, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v100 = v76.intern();
                    v78 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 23866, v78);
                }
                pG.l[12] = v100;
                if (((int)(NativeSupport.raw(23868, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(&0x5A003F00450018);
                    v99 = v80.intern();
                    v82 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 23868, v82);
                }
                pG.l[13] = v99;
                if (((int)(NativeSupport.raw(23869, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v98 = v84.intern();
                    v86 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 23869, v86);
                }
                pG.l[14] = v98;
                if (((int)(NativeSupport.raw(23871, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v97 = v88.intern();
                    v90 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 23871, v90);
                }
                pG.l[15] = v97;
                if (((int)(NativeSupport.raw(23873, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v96 = v92.intern();
                    v94 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 23873, v94);
                }
                pG.l[16] = v96;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3ee1c330  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = pG.e(arg0);
        v54 = v53;
        if (pG.l == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= pG.l.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((pG.l[0] == 0) || (v15 = pG.l[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((pG.l[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (pG.class == 0) {
            // goto LABEL_41;
        }
        if (pG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (pG.m == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, pG.class, pG.m);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v54 = v53;
        if (v53 == 0) {
            // goto LABEL_37;
        }
        if ((((int)v54) >= v53.length) || (((int)v54) < 0)) {
            // label LABEL_39:
            v19 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_41;
            // goto LABEL_60;
        }
        v53 = v53[v54];
        v54 = 0;
        if (Class.class == 0) {
            // goto LABEL_41;
        }
        if (self.getClassLoader == 0) {
            // goto LABEL_41;
        }
        if (pG.class == 0) {
            // label LABEL_37:
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_41:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        v25 = env;
        v53 = NativeSupport.raw(a1, Class.class, Class.forName, v53);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (pG.class == 0) {
            // goto LABEL_41;
        }
        if (pG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, pG.class, pG.l);
        v54 = v53;
        if (v53 != 0) {
            v53[v53] = v53;
            return null;
            // goto LABEL_41;
        }
        // goto LABEL_37;
        // goto LABEL_41;
        // label LABEL_60:
        v38 = NativeSupport.raw(a1);
        // goto LABEL_42;
        v38 = NativeSupport.raw(a1);
        // label LABEL_42:
        v41 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_58;
        }
        if ((NativeSupport.raw(a1, v38, Exception.class)) == 0) {
            // label LABEL_58:
            v49 = env;
            // goto LABEL_59;
        }
        v45 = new RuntimeException();
        if (v45 == 0) {
            return null;
        }
        if (v38 == 0) {
            // goto LABEL_54;
        }
        if (v45 != 0) {
            super.<init>(v38.toString());
            v49 = env;
            // label LABEL_59:
            NativeSupport.raw(a1, v45);
            return null;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef3ee1cb10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
            int v10;
            int v11;
            long v15;
            long v19;
            long v27;
            long v28;
            int v29;
            long v30;
            long v31;

        if (Class.class == 0) {
            // goto LABEL_34;
        }
        if (self.getDeclaredFields == 0) {
            // goto LABEL_34;
        }
        if (arg0 == 0) {
            // goto LABEL_31;
        }
        v27 = arg0.getDeclaredFields();
        if (v27 == 0) {
            // label LABEL_31:
            // label LABEL_32:
            // goto LABEL_34;
        }
        v31 = v27.length;
        if (((int)v31) > 0) {
            do {
                v31 = 0;
                if (v27 == 0) {
                    // goto LABEL_31;
                }
                if ((((int)v31) >= v27.length) || (((int)v31) < 0)) {
                    // goto LABEL_32;
                }
                v15 = v27[v31];
                if (Field.class == 0) {
                    // goto LABEL_34;
                }
                if (self.getName == 0) {
                    // goto LABEL_34;
                }
                if (v15 == 0) {
                    // goto LABEL_31;
                }
                v28 = v15.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (String.class == 0) {
                    // goto LABEL_34;
                }
                if (self.equals == 0) {
                    // goto LABEL_34;
                }
                if (v28 == 0) {
                    // goto LABEL_31;
                }
                v29 = v28.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (v29 != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_34;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_34;
                    }
                    v30 = v15.getType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_34;
                    }
                    if (v30 == arg2) {
                        if (0 == 0) {
                            return null;
                        }
                        v19 = env;
                        // goto LABEL_30;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    ++v10;
                }
                ++v11;
                v31 = v31;
            } while (v31 != 0);
        }
        if (0 != 0) {
            v19 = env;
            // label LABEL_30:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef3ee1cf90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (pG.class == 0) {
            // goto LABEL_4;
        }
        if (pG.c == 0) {
            // goto LABEL_4;
        }
        v30 = pG.c(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v30 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v30 = arg0.getInterfaces();
        if (v30 != 0) {
            v30 = 0;
            while (1) {
                v31 = v30.length;
                if (((int)v30) >= ((int)v31)) {
                    if (0 == 0) {
                        return null;
                    }
                    v27 = env;
                    // goto LABEL_33;
                }
                v31 = 0;
                if ((((int)v31) >= v30.length) || (((int)v31) < 0)) {
                    // goto LABEL_26;
                }
                v30 = v30[v31];
                if (pG.class == 0) {
                    // goto LABEL_4;
                }
                if (pG.d == 0) {
                    // goto LABEL_4;
                }
                v30 = pG.d(v30);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v30 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v15;
        }
                v30 = ++v16;
                if (v30 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v27 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v30);
        }
    }

    // native EA: 0x46ef3ee1d370  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
            byte v16;
            int v33;
            long v57;
            int v65;
            int v73;
            long v80;
            long v91;
            long v92;
            long v94;
            int v97;
            byte v108;
            long v113;
            long v119;
            long v124;
            long v128;
            long v131;
            long v142;
            long v146;
            long v148;
            long v150;
            long v151;
            long v152;
            long v156;
            long v161;
            long v164;
            long v165;
            Object[] v197 = new Object[4];
            Object[] v198 = new Object[15];

        if (pG.class == 0) {
            // goto LABEL_4;
        }
        if (pG.e == 0) {
            // goto LABEL_4;
        }
        v150 = pG.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pG.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (pG.l == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= pG.l.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (pG.l[0] != 0) {
            v16 = pG.l[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (pG.m == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (pG.m == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < pG.m.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (pG.m[0] != 0) {
                        v150 = pG.m[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (pG.m[0] != 0) {
                            v150 = pG.m[0].substring(v151);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v151 = 36;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.parseLong == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Long.parseLong(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (pG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pG.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = pG.f(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v33 = v150 + 1;
                            v151 = 8;
                            v152 = v33;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.indexOf == 0) {
                                // goto LABEL_4;
                            }
                            if (pG.m[0] != 0) {
                                v150 = pG.m[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (pG.m[0] != 0) {
                                    v150 = pG.m[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (pG.m[0] != 0) {
                                        v150 = pG.m[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = pG.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (pG.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = pG.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (pG.l == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v151 = v150;
                                                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v124 = new AbstractMap.SimpleImmutableEntry();
                                                if (v124 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_133:
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v124 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>(v150, v150);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (pG.l == 0) {
                                                    // goto LABEL_182;
                                                }
                                                pG.l[(int)v151] = v124;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (0 == 0) {
                                                    return null;
                                                }
                                                v113 = env;
                                                // goto LABEL_118;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getInterfaces == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.getInterfaces();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v57 = 0 & 0xFFFFFFFF00000000;
                                                v150 = 0;
                                                v151 = v150.length;
                                                if (((int)v150) < ((int)v151)) {
                                                    while (1) {
                                                        v161 = v156;
                                                        v151 = 0;
                                                        if ((((int)v151) >= v150.length) || (((int)v151) < 0)) {
                                                            // goto LABEL_107;
                                                        }
                                                        v150 = v150[v151];
                                                        if (pG.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (pG.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = pG.d(v150);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v150 != 0) {
                                                            v151 = v150;
                                                            v119 = new AbstractMap.SimpleImmutableEntry();
                                                            if (v119 != 0) {
                                                                // goto LABEL_133;
                                                            }
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)v161) >= 0xFF) {
                                                        } else {
                                                            v73 = v161 + 1;
                                                        }
                                                        v150 = v57 + 1;
                                                        if (v150 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v65 = v57 + 1;
                                                        v80 = ((int)(v57 + 1)) | (v57 & 0xFFFFFFFF00000000);
                                                        v151 = v150.length;
                                                        if (((int)v150) >= v150.length) {
                                                            // goto LABEL_75;
                                                        }
                                                    }
                                                }
                                                // label LABEL_75:
        }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getName == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (pG.m[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pG.m[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(23874, v165))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v92 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v165 = v92.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v94 = NewGlobalRef(v165);
                                                v91 = sub_46EF4360ED20(a1, 23874, v94);
                                            }
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.equals == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.equals(v91);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v150) != 0) {
                                                if (StringBuffer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v128 = new StringBuffer();
                                                if (v128 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(23876, v164))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v164 = v146.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v148 = NewGlobalRef(v164);
                                                    v131 = sub_46EF4360ED20(a1, 23876, v148);
                                                }
                                                if (self.append == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 != 0) {
                                                    v150 = v128.append(v131);
                                                    if (0 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = 0.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = v150.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v150);
                                                    v142 = new RuntimeException();
                                                    if (v142 != 0) {
                                                        if (v128 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v152 = v128.toString();
                                                        if (v142 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        super.<init>(v152);
                                                        Throw(v142);
                                                    }
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_182;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getSuperclass == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (pG.m[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pG.m[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = pG.m[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (pG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (pG.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = pG.f(&0x245434F211FA0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = pG.m[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (pG.class == 0) {
                                                // goto LABEL_4;
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_182;
                                    // label LABEL_4:
                                    if (0 != 0) {
                                        PopLocalFrame(0);
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                    // label LABEL_182:
                    // label LABEL_183:
                    // goto LABEL_4;
                }
                // label LABEL_107:
                // goto LABEL_183;
            }
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v108 = pG.l[0] instanceof AbstractMap.SimpleImmutableEntry;
        if (v108 == 0) {
            // label LABEL_120:
            // goto LABEL_183;
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        if (self.getKey == 0) {
            // goto LABEL_4;
        }
        if (pG.l[0] == 0) {
            // goto LABEL_182;
        }
        v150 = pG.l[0].getKey();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Field.class == 0) {
            // goto LABEL_4;
        }
        if ((v150 instanceof Field) == 0) {
            // goto LABEL_120;
        }
        if (0 != 0) {
            v113 = env;
            // label LABEL_118:
            NativeSupport.raw(a1, v150);
        }
    }

    // native EA: 0x46ef3ee1f350  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v17;
            long v21;
            int v32;
            int v33;
            int v39;
            long v55;
            long v59;
            long v60;
            int v61;
            long v62;
            long v63;
            long v65;
            long v66;

        if (Class.class == 0) {
            // goto LABEL_51;
        }
        if (self.getDeclaredMethods == 0) {
            // goto LABEL_51;
        }
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v59 = arg0.getDeclaredMethods();
        if (v59 == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        v66 = v59.length;
        if (v59.length > 0) {
            do {
                v66 = 0;
                if (v59 == 0) {
                    // goto LABEL_48;
                }
                if ((((int)v66) >= v59.length) || (((int)v66) < 0)) {
                    // label LABEL_57:
                    // goto LABEL_49;
                }
                v21 = v59[v66];
                if (Method.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getName == 0) {
                    // goto LABEL_51;
                }
                if (v21 == 0) {
                    // goto LABEL_48;
                }
                v60 = v21.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (String.class == 0) {
                    // goto LABEL_51;
                }
                if (self.equals == 0) {
                    // goto LABEL_51;
                }
                if (v60 == 0) {
                    // goto LABEL_48;
                }
                v61 = v60.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (v61 != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getReturnType == 0) {
                        // goto LABEL_51;
                    }
                    v62 = v21.getReturnType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_51;
                    }
                    if (v62 == arg2) {
                        if (self.getParameterTypes == 0) {
                            // goto LABEL_51;
                        }
                        v63 = v21.getParameterTypes();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (v63 == 0) {
                            // goto LABEL_48;
                        }
                        v66 = arg3;
                        if (v63.length == arg3) {
                            if (arg3 > 0) {
                                while (1) {
                                    v66 = 0;
                                    if (v63 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((((int)v66) >= v63.length) || (((int)v66) < 0)) {
                                        // goto LABEL_57;
                                    }
                                    v65 = v63[v66];
                                    if (arg4 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((0 >= arg4.length) || (0 < 0)) {
                                        // goto LABEL_57;
                                    }
                                    if (v65 != arg4[0]) {
                                        // goto LABEL_31;
                                    }
                                    if (0 >= 0xFF) {
                                    } else {
                                        ++v32;
                                    }
                                    ++v33;
                                    v66 = arg3;
                                    if (arg3 == 0) {
                                        // goto LABEL_59;
                                    }
                                }
                            }
                            // label LABEL_59:
                            if (0 != 0) {
                                v55 = env;
                                // goto LABEL_56;
                            }
                            return null;
                        }
                    }
                }
                // label LABEL_31:
                v39 = 0 + 1;
                if (v39 >= 0x100) {
        }
                v66 = v59.length;
                v17 = 0 + 1;
            } while ((0 + 1) != v59.length);
        }
        if (0 != 0) {
            v55 = env;
            // label LABEL_56:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef3ee1fad0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (pG.class == 0) {
            // goto LABEL_4;
        }
        if (pG.c == 0) {
            // goto LABEL_4;
        }
        v37 = pG.c(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v37 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v37 = arg0.getInterfaces();
        if (v37 != 0) {
            v37 = 0;
            while (1) {
                v38 = v37.length;
                if (((int)v37) >= ((int)v38)) {
                    if (0 == 0) {
                        return null;
                    }
                    v33 = env;
                    // goto LABEL_33;
                }
                v38 = 0;
                if ((((int)v38) >= v37.length) || (((int)v38) < 0)) {
                    // goto LABEL_26;
                }
                v37 = v37[v38];
                if (pG.class == 0) {
                    // goto LABEL_4;
                }
                if (pG.d == 0) {
                    // goto LABEL_4;
                }
                v37 = pG.d(v37);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v37 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v18;
        }
                v19 = 0 + 1;
                v37 = 0 + 1;
                if (v37 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v37);
        }
    }

    // native EA: 0x46ef3ee1ff30  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
            byte v16;
            int v32;
            int v37;
            byte v41;
            int v48;
            int v56;
            long v59;
            int v67;
            int v78;
            long v102;
            long v103;
            long v105;
            int v108;
            long v118;
            long v120;
            long v138;
            int v152;
            long v169;
            long v170;
            long v172;
            int v176;
            long v188;
            long v192;
            long v194;
            long v195;
            long v197;
            int v216;
            int v217;
            long v220;
            long v221;
            long v223;
            int v225;
            long v232;
            Object[] v238 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v240 = new Object[4];
            Object[] v241 = new Object[6];
            long v303;
            long v304;
            long v305;
            long v306;
            long v308;
            long v310;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v321;

        if (pG.class == 0) {
            // goto LABEL_4;
        }
        if (pG.e == 0) {
            // goto LABEL_4;
        }
        v315 = pG.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pG.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (pG.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= pG.l.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((pG.l[0] == 0) || (v16 = pG.l[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = pG.l[0] instanceof AbstractMap.SimpleImmutableEntry;
            if (v41 == 0) {
                // label LABEL_53:
                // goto LABEL_290;
            }
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            if (self.getKey == 0) {
                // goto LABEL_4;
            }
            if (pG.l[0] != 0) {
                v315 = pG.l[0].getKey();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Method.class == 0) {
                    // goto LABEL_4;
                }
                if ((v315 instanceof Method) != 0) {
                    return null;
                }
                // goto LABEL_53;
            }
            // label LABEL_289:
            // label LABEL_290:
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.m == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.m.length) || (((int)v316) < 0)) {
            // label LABEL_272:
            // goto LABEL_290;
        }
        v316 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 36;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.parseLong == 0) {
            // goto LABEL_4;
        }
        v315 = Long.parseLong(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pG.class == 0) {
            // goto LABEL_4;
        }
        if (pG.f == 0) {
            // goto LABEL_4;
        }
        v315 = pG.f(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = v315 + 1;
        v316 = 8;
        v317 = v32;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 8;
        v313 = v315 + 1;
        v317 = v315 + 1;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v321 = 0;
            if (self.indexOf == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v316 = (int)(((int)(v315 >>> 32)) >>> 32);
            v316 = -1;
            if (((int)v315) < 0) {
                break;
            }
            if (0 < 0xFF) {
                v48 = 0 + 1;
        }
            v316 = 8;
            v317 = v315 + 1;
            v37 = v321 - 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
        }
        v315 = ~((int)v321);
        v56 = ~((int)v321);
        if (((int)v321) >= 0) {
            sub_46EF43746ED0(stack, (int)v315);
            if (v238[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        if ((Class.class == 0) || (v59 = new Class[(int)v315], , v59 == 0)) {
            // label LABEL_4:
            if (0 != 0) {
            }
            return null;
        }
        v310 = -((int)v321);
        if (((-((int)v321)) >= 0) && (((int)v321) != 0)) {
            while (1) {
                v321 = 0;
                v314 = 0;
                v316 = 8;
                v317 = v313;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.indexOf == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = 36;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.parseLong == 0) {
                    // goto LABEL_4;
                }
                v315 = Long.parseLong(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (pG.class == 0) {
                    // goto LABEL_4;
                }
                if (pG.f == 0) {
                    // goto LABEL_4;
                }
                v315 = pG.f(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v321) < v56) {
                    v316 = v321;
                    if (v59 == 0) {
                        // goto LABEL_289;
                    }
                    v59[(int)v321] = v315;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                v316 = 1;
                v308 = v315 + 1;
                v315 = v315 + 1;
                if (((int)v314) >= 0xFF) {
                } else {
                    v78 = v314 + 1;
                }
                v67 = v321 + 1;
                v315 = v67;
                v316 = v310;
                if (((int)v310) == v67) {
                    // goto LABEL_94;
                }
            }
        }
        // label LABEL_94:
        v310 = v78;
        v318 = v56;
        if (pG.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (pG.c == 0) {
                // goto LABEL_4;
            }
            v315 = pG.c(&AbstractMap.SimpleImmutableEntry.m[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 != 0) {
                break;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getName == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(23879, v303))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v103 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v303 = v103.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v105 = NewGlobalRef(v303);
                v102 = sub_46EF4360ED20(a1, 23879, v105);
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.equals == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_289;
            }
            v315 = v315.equals(v102);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v315) != 0) {
                // goto LABEL_138;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getSuperclass == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = pG.f(&0x245434F211FA0);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.m[0].getInterfaces();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v315 = 0;
                        v138 = 0 & 0xFFFFFFFF00000000;
                        v312 = 0;
                        while (1) {
                            v314 = v310;
                            v316 = v315.length;
                            if (((int)v315) >= ((int)v316)) {
                                // goto LABEL_158;
                            }
                            v316 = v312;
                            if ((((int)v316) >= v315.length) || (((int)v316) < 0)) {
                                // goto LABEL_272;
                            }
                            v315 = v315[v316];
                            v318 = v56;
                            if (pG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pG.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = pG.d(v315);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v315 != 0) {
                                break;
                            }
                            if (((int)v314) >= 0xFF) {
                            } else {
                                v152 = v314 + 1;
                            }
                            v138 = ((int)(v138 + 1)) | (v138 & 0xFFFFFFFF00000000);
                            v315 = v138 + 1;
                            v312 = v138 + 1;
                            if (v315 == 0) {
                                // goto LABEL_289;
                            }
                        }
                        if (pG.l == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = v315;
                        if (AbstractMap.SimpleImmutableEntry.class == 0) {
                            // goto LABEL_4;
                        }
                        v188 = new AbstractMap.SimpleImmutableEntry();
                        if (v188 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v188 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>(v315);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (pG.l == 0) {
                            // goto LABEL_289;
                        }
                        pG.l[(int)v316] = v188;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (0 == 0) {
                            return null;
                        }
                        v120 = env;
                        // goto LABEL_51;
                    }
                    // label LABEL_158:
                    v321 = v314;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(23880, v304))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v170 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v304 = v170.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v172 = NewGlobalRef(v304);
                        v169 = sub_46EF4360ED20(a1, 23880, v172);
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.equals == 0) {
                        // goto LABEL_4;
                    }
                    if (v315 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = v315.equals(v169);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v315) != 0) {
                        if (StringBuffer.class == 0) {
                            // goto LABEL_4;
                        }
                        v192 = new StringBuffer();
                        if (v192 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)(NativeSupport.raw(23884, v305))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v195 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v305 = v195.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v197 = NewGlobalRef(v305);
                            v194 = sub_46EF4360ED20(a1, 23884, v197);
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v192.append(v194);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (pG.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pG.l[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (pG.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pG.l[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v138);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 40;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v56 > 0) {
                            v317 = 0;
                            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.m[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.m[0][0];
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.getName == 0) {
                                    // goto LABEL_4;
                                }
                                if (v316 == 0) {
                                    // goto LABEL_289;
                                }
                                v316 = v316.getName();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v316);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v315 = ++v216;
                                v316 = v56;
                                if (v56 <= 0) {
                                    if (((int)(v308 - 255)) <= 0xFFFFFEFF) {
                                    }
                                    // goto LABEL_276;
                                }
                                if (((int)(NativeSupport.raw(23885, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    v221 = NativeSupport.newString(&2097196);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v306 = v221.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v223 = NewGlobalRef(v306);
                                    v220 = sub_46EF4360ED20(a1, 23885, v223);
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v220);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v225 = v308 + 1;
                                if (((int)(v308 + 1)) >= 0x100) {
        }
                                v321 = 0;
                                v317 = 0;
                                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.m[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.m[0].toString();
                            if (v232 == 0) {
                                // goto LABEL_289;
                            }
                            super.<init>(v317);
                            Throw(v232);
                        }
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getSuperclass == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getSuperclass();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // label LABEL_187:
                            // goto LABEL_188;
                        }
                    } else {
                        if (pG.class == 0) {
                            // goto LABEL_4;
                        }
                        if (pG.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = pG.f(&0x245434F211FA0);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // goto LABEL_187;
                        }
                    }
                    // label LABEL_188:
                    v313 = v176;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                }
                // goto LABEL_4;
            }
            if (v310 >= 0xFF) {
            } else {
                v108 = v310 + 1;
            }
            v313 = v108;
            v318 = v56;
            if (pG.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v118 = new AbstractMap.SimpleImmutableEntry();
        if (v118 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v118 == 0) {
            // goto LABEL_289;
        }
        super.<init>(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Class.l == 0) {
            // goto LABEL_289;
        }
        Class.l[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ee23450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v16;
            long v20;
            long v21;
            long v25;
            long v28;
            long v35;
            long v40;
            long v46;
            long v47;
            long v50;
            byte v54;
            long v67;
            byte v71;
            long v91;
            long v93;
            long v94;
            long v96;
            long v102;
            long v106;
            long v109;
            long v111;
            long v112;
            long v114;
            long v120;
            long v124;
            long v130;
            long v134;
            long v139;
            long v140;
            long v141;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;

        v140 = 0;
        v139 = arg2.charAt(v140);
        if ((((int)(v139 - 202)) > 0x1D) || (, !(_bittest(&536871169, (int)(v139 + 54))))) {
            if (((int)v139) != 122) {
                if (pG.class == 0) {
                    // goto LABEL_19;
                }
                if (pG.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (pG.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, pG.class, pG.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (pG.l == 0) {
                    // label LABEL_219:
                    v47 = NativeSupport.raw(a1);
                    // label LABEL_220:
                    v28 = env;
                    if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                        // goto LABEL_24;
                    }
                    // goto LABEL_224;
                    // goto LABEL_223;
                }
                v139 = NativeSupport.raw(a1, pG.class, pG.l);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (pG.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, pG.class, pG.e, arg4);
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (v139 == 0) {
                    // goto LABEL_216;
                }
                if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                    // goto LABEL_217;
                }
                v139 = v139[v140];
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
                if (v71 != 0) {
                    if (AbstractMap.SimpleImmutableEntry.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getValue == 0) {
                        // goto LABEL_48;
                    }
                    if (v139 == 0) {
                        // goto LABEL_216;
                    }
                    v139 = v139.getValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_48;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_48;
                    }
                    if ((v139 instanceof Class) != 0) {
                        if (Method.class == 0) {
                            // goto LABEL_48;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_48;
                        }
                        if (v139 != 0) {
                            v139 = v139.getName();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getReturnType == 0) {
                                // goto LABEL_48;
                            }
                            if (v139 != 0) {
                                v139 = v139.getReturnType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (self.getParameterTypes == 0) {
                                    // goto LABEL_48;
                                }
                                if (v139 != 0) {
                                    v140 = v139.getParameterTypes();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    v67 = env;
                                    v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (v139 == 238) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 243) {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        } else {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        }
                                    }
                                    if (self.findSpecial == 0) {
                                        // goto LABEL_48;
                                    }
                                    v139 = arg0.findSpecial(v139);
                                    // goto LABEL_176;
                                    // goto LABEL_48;
                                    // goto LABEL_216;
                                    // label LABEL_106:
                                    v47 = NativeSupport.raw(a1);
                                    // goto LABEL_220;
                                }
                            }
                        }
                        // label LABEL_216:
                        // label LABEL_217:
                        v46 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_48;
                        // goto LABEL_219;
                    }
        }
                // goto LABEL_217;
            }
        }
        if (pG.class == 0) {
            // goto LABEL_19;
        }
        if (pG.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, pG.class, pG.g, arg4);
        v20 = env;
        if (pG.l == 0) {
            // label LABEL_197:
            v21 = NativeSupport.raw(a1);
            // label LABEL_198:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v106 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_223;
        }
        v139 = NativeSupport.raw(a1, pG.class, pG.l);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (pG.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, pG.class, pG.e, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v139 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_195;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v139 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v139) {
                            case 210:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 122:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_14;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        // label LABEL_176:
                        if (MethodType.class == 0) {
                            // goto LABEL_203;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_203;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_203;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_203;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v25 = NativeSupport.raw(a1);
        // label LABEL_20:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_156;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(23886, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 23886, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(23887, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 23887, v111);
                }
                // goto LABEL_129;
            }
        }
        if (v94 == 0) {
            // goto LABEL_156;
        }
        v140 = v94.toString();
        // label LABEL_129:
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(23888, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 23888, v114);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_156;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3ee25260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
            int v11;
            long v12;
            byte v14;
            long v18;
            int v19;
            long v20;
            long v21;
            long v33;
            long v42;
            long v43;
            long v44;
            long v45;

        if (arg4 == 0) {
            // goto LABEL_35;
        }
        v43 = 2;
        v11 = arg4.length - 2;
        if (((arg4.length - 2) >= arg4.length) || (v11 < 0)) {
            // goto LABEL_36;
        }
        v12 = arg4[(int)v11];
        v14 = v12 instanceof Long;
        if (v14 != 0) {
            if (v12 != 0) {
                v18 = v12.longValue();
                v19 = arg4.length - 1;
                if (v19 < arg4.length) {
                    v20 = arg4[(int)v19];
                    if ((v20 instanceof Long) != 0) {
                        if (v20 != 0) {
                            v21 = v20.longValue();
                            v42 = pG.b(arg0);
                            v43 = Object.explicitCastArguments(v42);
                            arg1.setTarget(v43);
                            v44 = arg4.length;
                            if (v42 != 0) {
                                v42 = v42.asSpreader(Object[].class);
                                v43 = (int)(((int)(arg4 >>> 32)) >>> 32);
                                v43 = 1;
                                v33 = new Object[(int)v43];
                                if (v33 != 0) {
                                    v45 = 0;
                                    v33[0] = arg4;
                                    v42 = InternalUtil.invokeMethodHandle(v42);
                                }
                                return null;
                            }
                        }
                        // goto LABEL_35;
                    }
                    // goto LABEL_41;
                }
                // label LABEL_36:
                // goto LABEL_37;
            }
            // label LABEL_35:
            // goto LABEL_37;
        }
        // label LABEL_41:
        // label LABEL_37:
    }

    // native EA: 0x46ef3ee258e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v20;
            long v21;
            long v29;
            long v30;
            long v33;
            long v36;
            long v39;
            long v41;
            long v43;
            long v46;
            long v55;
            long v58;
            long v60;
            long v62;
            long v65;
            long v72;
            long v74;
            long v76;
            long v77;
            long v79;
            long v81;
            long v85;
            long v86;
            long v87;
            long v91;
            long v92;
            long v93;
            Object[] v105 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (pG.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_96;
        }
        v21 = NativeSupport.raw(a1, 5, Class.class, 0);
        v20 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 0, MethodHandles.Lookup.class);
        v20 = env;
        if (MutableCallSite.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 1, MutableCallSite.class);
        v20 = env;
        if (String.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 2, String.class);
        v20 = env;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 3, MethodType.class);
        v20 = env;
        if (Object[].class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 4, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v29 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v62 = env;
        if (pG.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
        v85 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        v87 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v85 != 0) {
            v85 = v85.asCollector(Object[].class);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v86 = 0;
            v87 = 4;
            v65 = new Object[4];
            if (v65 == 0) {
                // goto LABEL_19;
            }
            v65[0] = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[1] = v10;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[2] = arg1;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[3] = arg2;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, insertArguments, v85);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v85);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (MutableCallSite.class == 0) {
                // goto LABEL_19;
            }
            if (self.setTarget == 0) {
                // goto LABEL_19;
            }
            if (v10 != 0) {
                v10.setTarget(v85);
                return null;
                // goto LABEL_19;
            }
            // goto LABEL_102;
            // label LABEL_96:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        // label LABEL_102:
        v76 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        v30 = NativeSupport.raw(a1);
        // label LABEL_20:
        v33 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        if ((NativeSupport.raw(a1, v30, Exception.class)) == 0) {
            // label LABEL_64:
            v55 = env;
            // label LABEL_65:
            NativeSupport.raw(a1, v30);
            return null;
        }
        v36 = new RuntimeException();
        if (v36 == 0) {
            return null;
        }
        v39 = new StringBuilder();
        if (v39 == 0) {
            return null;
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(23881, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 23881, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(23882, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 23882, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(23883, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 23883, v79);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v46);
        if (arg2 == 0) {
            // goto LABEL_61;
        }
        v87 = arg2.toString();
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v87);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.toString();
        if (v36 != 0) {
            super.<init>(v86, pG.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ee26a90  (()V)
    // lift confidence: low
    private static void _c7ae2c2ca09b19933ec2ecfc0567f168() {
            long v14;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v51;
            long v53;
            int v57;
            long v61;
            long v63;
            long v66;
            long v71;
            long v79;
            long v82;
            long v91;
            long v93;
            long v99;
            long v100;
            long v102;
            long v103;
            long v105;
            int v107;
            int v110;
            long v117;
            long v124;
            long v126;
            long v127;
            long v129;
            int v133;
            int v136;
            int v137;
            int v140;
            long v141;
            long v150;
            long v151;
            long v153;
            long v162;
            int v164;
            int v167;
            long v168;
            int v169;
            int v178;
            long v179;
            long v181;
            int v184;
            long v185;
            int v190;
            long v197;
            long v204;
            long v209;
            long v210;
            long v212;
            long v217;
            long v218;
            long v220;
            long v224;
            long v228;
            int v229;
            long v237;
            int v240;
            int v241;
            long v251;
            long v256;
            long v258;
            long v259;
            long v261;
            long v275;
            long v276;
            long v278;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            int v314;
            int v316;
            long v318;
            int v319;
            long v321;
            int v322;
            long v324;
            int v325;
            long v327;
            int v328;
            int v330;
            int v334;
            long v335;
            int v336;
            long v337;
            int v338;
            long v339;
            int v340;
            long v341;
            int v342;
            long v343;
            int v344;
            long v345;
            int v346;
            long v347;
            int v348;
            long v349;
            int v350;
            long v361;
            long v368;
            long v370;
            long v372;
            long v373;
            long v375;
            long v378;
            long v380;
            long v382;
            long v384;
            long v386;
            long v388;
            long v390;
            long v392;
            int v399;
            int v403;
            long v412;
            long v421;
            long v422;
            long v423;
            long v424;
            long v427;
            long v428;
            long v429;
            long v430;
            long v432;
            long v433;
            long v434;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            long v460;
            int v526;
            int v529;
            Object[] v530 = new Object[2];
            Object[] v532 = new Object[2];
            Object[] v534 = new Object[2];
            Object[] v536 = new Object[4];
            Object[] v538 = new Object[4];
            Object[] v539 = new Object[4];
            Object[] v540 = new Object[6];
            Object[] v541 = new Object[12];
            Object[] v543 = new Object[112];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v421 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v421 == 0) {
            // goto LABEL_413;
        }
        v421 = v421.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ad == 0) {
            // goto LABEL_4;
        }
        v421 = odd.Ad(v421);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pG.class == 0) {
            // goto LABEL_4;
        }
        if (pG.a == 0) {
            // goto LABEL_4;
        }
        pG.a = v421;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = pG.a ^ 0x191748834B4F;
        v421 = (int)(((pG.a ^ 0x191748834B4F) >> 32) >>> 32);
        v421 = 17;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v421 = new Object[(int)v421];
        if (v421 == 0) {
            // goto LABEL_4;
        }
        if (pG.l == 0) {
            // goto LABEL_4;
        }
        pG.l = v421;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v421 = 17;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v421 = new String[(int)v421];
        if (v421 == 0) {
            // goto LABEL_4;
        }
        if (pG.m == 0) {
            // goto LABEL_4;
        }
        pG.m = v421;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pG.a == 0) {
            // goto LABEL_4;
        }
        pG.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v421 = 3;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v421 = new String[(int)v421];
        if (v421 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v423.m256i_i64[0] = v26;
        v423.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v423.m256i_i64[0] == 0) {
            // goto LABEL_413;
        }
        super.<init>(v423.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pG.class == 0) {
            // goto LABEL_4;
        }
        if (pG.e == 0) {
            // goto LABEL_4;
        }
        pG.e = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v423.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(23893, v449))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v61 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v63 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v63[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v63[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v61.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v82 = env;
            NativeSupport.raw(a1, v79, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v79[1] = Long.TYPE;
            v79[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v93 = new Object[3];
            v93[0] = v61;
            v93[1] = "\u00ee";
            v93[2] = v91;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v449 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v449 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 23893, v99);
        }
        v32 = new Object[3];
        v32[0] = v421;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(23894, v460))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v100 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v460 = v100.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v460);
            v42 = sub_46EF4360ED20(a1, 23894, v102);
        }
        v421 = Cipher.getInstance(v42);
        v422 = (int)(((int)(v421 >>> 32)) >>> 32);
        v422 = 2;
        if (((int)(NativeSupport.raw(23895, v459))) != 0) {
        } else {
            __rdtsc();
            v103 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v459 = v103.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v105 = NewGlobalRef(v459);
            v47 = sub_46EF4360ED20(a1, 23895, v105);
        }
        v423.m256i_i64[0] = v47;
        v423.m256i_i64[0] = SecretKeyFactory.getInstance(v423);
        v423.m256i_i32[2] = 8;
        v51 = new byte[8];
        v423.m256i_i64[1] = v51;
        if (v51 != 0) {
            v423.m256i_i64[2] = v51;
            v423.m256i_i32[6] = 0;
            v53 = HIBYTE(pG.a);
            v424 = (int)(((int)(v53 >>> 32)) >>> 32);
            v432 = (byte)v53;
            v424 = (byte)v53;
            if ((v423.m256i_i32[6] >= v51.length) || (v423.m256i_i32[6] < 0)) {
                // goto LABEL_401;
            }
            NativeSupport.setByteArrayRegion(v51, v423.m256i_u32[6], 1, v424);
            do {
                v423.m256i_i64[2] = v423.m256i_i64[1];
                v423.m256i_i32[6] = 1;
                v424 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v423.m256i_i64[1] == 0) {
                    // goto LABEL_413;
                }
                v110 = v423.m256i_i64[1].length;
                if ((v423.m256i_i32[6] >= v110) || (v423.m256i_i32[6] < 0)) {
                    // goto LABEL_401;
                }
                NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                if (0 >= 0xFF) {
                    v529 = *v423.m256i_i8;
                    *v423.m256i_i8 = v529;
                } else {
                    v107 = 0 + 1;
                }
                v423.m256i_i32[4] = ++v57;
                v423.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v423.m256i_i64[2] = new DESKeySpec();
            if (v423.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v423.m256i_u64[2]) = *(v423.m256i_u64[1]);
            v423.m256i_i64[1] = v423.m256i_i64[3];
            v423.m256i_i64[2] = v423.m256i_i64[3];
            v423.m256i_i64[3] = v423.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v423.m256i_i64[2] == 0) {
                // goto LABEL_413;
            }
            super.<init>(v423.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v423.m256i_i64[0] == 0) {
                // goto LABEL_413;
            }
            v423.m256i_i64[0] = v423.m256i_i64[0].generateSecret(v423.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v117 = new IvParameterSpec();
            v423.m256i_i64[1] = v117;
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v423.m256i_i64[2] = v117;
            v423.m256i_i32[6] = 8;
            v423.m256i_i64[3] = new byte[8];
            if (v423.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v423.m256i_i64[2] == 0) {
                // goto LABEL_413;
            }
            super.<init>(v423.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v421 == 0) {
                // goto LABEL_413;
            }
            v421.init(v422);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v421 = 20;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v124 = new String[(int)v421];
            if (v124 == 0) {
                // goto LABEL_4;
            }
            v421 = 0;
            if (((int)(NativeSupport.raw(23896, v458))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v127 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v458 = v127.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v129 = NewGlobalRef(v458);
                v126 = sub_46EF4360ED20(a1, 23896, v129);
            }
            v421 = sub_46EF4360F510(a1, v126);
            // label LABEL_134:
            v427 = v107;
            v140 = (-1) + 1;
            v422 = (-1) + 1;
            v141 = (int)(((int)(v422 >>> 32)) >>> 32);
            v423.m256i_i32[2] = 16;
            v141 = (16 + (-1)) + 1;
            v423.m256i_i64[0] = v141;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v126 == 0) {
                // goto LABEL_413;
            }
            v421 = v126.substring(v422);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v429 = v427;
                v448 = 0;
                v433 = v421;
                v422 = -1;
                if (((int)(NativeSupport.raw(23907, v456))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v151 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v456 = v151.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v153 = NewGlobalRef(v456);
                    v150 = sub_46EF4360ED20(a1, 23907, v153);
                }
                v423.m256i_i64[0] = v150;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v421 == 0) {
                    // goto LABEL_413;
                }
                v422 = v421.getBytes(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v423.m256i_i64[0] = v422;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v421 == 0) {
                    // goto LABEL_413;
                }
                v422 = v421.doFinal(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (pG.class == 0) {
                    // goto LABEL_4;
                }
                if (pG.a == 0) {
                    // goto LABEL_4;
                }
                v422 = pG.a(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v422 == 0) {
                    // goto LABEL_413;
                }
                v422 = v422.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v429) >= 0xFF) {
                    v162 = v422;
                } else {
                    v164 = v429 + 1;
                }
                v434 = v164;
                v423.m256i_i32[0] = v448;
                v423.m256i_i64[0] = v422;
                if (((int)v162) == 0) {
                    break;
                }
                if (v124 == 0) {
                    // goto LABEL_413;
                }
                v124[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v421 = v140 + 16;
                v167 = v140 + 16;
                v422 = __PAIR64__((int)(v421 >>> 32), v433);
                if ((v140 + 16) < ((int)v433)) {
                    v422 = v167;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v126 == 0) {
                        // goto LABEL_413;
                    }
                    v421 = v126.charAt(v422);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v190 = v448 + 1;
                    v133 = v434 + 1;
                    v136 = v448 + 1;
                    if (((int)v434) == 255) {
                    }
                    // goto LABEL_134;
                }
                if (((int)(NativeSupport.raw(23902, v457))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v179 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v457 = v179.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v181 = NewGlobalRef(v457);
                    v168 = sub_46EF4360ED20(a1, 23902, v181);
                }
                v421 = sub_46EF4360F510(a1, v168);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_185:
                v427 = v434;
                v184 = (-1) + 1;
                v422 = v184;
                v185 = (int)(((int)(v422 >>> 32)) >>> 32);
                v423.m256i_i32[2] = 16;
                v185 = 16 + v184;
                v423.m256i_i64[0] = v185;
                if (v168 == 0) {
                    // goto LABEL_413;
                }
                v421 = v168.substring(v422);
                v137 = v448 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v427 == 0) {
                // goto LABEL_413;
            }
            v427[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v421 = v140 + 16;
            v169 = v140 + 16;
            v422 = __PAIR64__((int)(v421 >>> 32), v433);
            if ((v140 + 16) < ((int)v433)) {
                v422 = v169;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v421 == 0) {
                    // goto LABEL_413;
                }
                v421 = v421.charAt(v422);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v434) == 255) {
                } else {
                    v178 = v434 + 1;
                }
                // goto LABEL_185;
            }
            pG.b = v427;
            v197 = new ConcurrentHashMap();
            if (v197 != 0) {
                if (v197 == 0) {
                    // goto LABEL_413;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (pG.class == 0) {
                    // goto LABEL_4;
                }
                if (pG.c == 0) {
                    // goto LABEL_4;
                }
                pG.c = v197;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v204 = new HashMap();
                if (v204 == 0) {
                    // goto LABEL_4;
                }
                v423.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v204 == 0) {
                    // goto LABEL_413;
                }
                super.<init>(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (pG.class == 0) {
                    // goto LABEL_4;
                }
                if (pG.j == 0) {
                    // goto LABEL_4;
                }
                pG.j = v204;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(23911, v455))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v210 = NativeSupport.newString(stack);
                    v455 = v210.intern();
                    v212 = NewGlobalRef(v455);
                    v209 = sub_46EF4360ED20(a1, 23911, v212);
                    // goto LABEL_221;
                    // goto LABEL_4;
                }
                // label LABEL_221:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v421 = Cipher.getInstance(v209);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v422 = (int)(((int)(v421 >>> 32)) >>> 32);
                v422 = 2;
                if (((int)(NativeSupport.raw(23913, v454))) == 0) {
                    __rdtsc();
                    v218 = NativeSupport.newString(&4522052);
                    v454 = v218.intern();
                    v220 = NewGlobalRef(v454);
                    v217 = sub_46EF4360ED20(a1, 23913, v220);
                    // goto LABEL_230;
                    // goto LABEL_4;
                }
                // label LABEL_230:
                v423.m256i_i64[0] = v217;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v423.m256i_i64[0] = SecretKeyFactory.getInstance(v423);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v423.m256i_i32[2] = 8;
                v224 = new byte[8];
                v423.m256i_i64[1] = v224;
                if (v224 == 0) {
                    // goto LABEL_4;
                }
                v423.m256i_i64[2] = v224;
                v423.m256i_i32[6] = 0;
                v424 = __PAIR64__((int)(v53 >>> 32), v432);
                if ((v423.m256i_i32[6] < v224.length) && (v423.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v224, v423.m256i_u32[6], 1, v424);
                    do {
                        v423.m256i_i64[2] = v423.m256i_i64[1];
                        v428 = 1;
                        v423.m256i_i32[6] = 1;
                        v237 = ((long)(v14 << 8)) >> 56;
                        v424 = (int)(((int)(v237 >>> 32)) >>> 32);
                        v424 = (byte)v237;
                        if (v423.m256i_i64[1] == 0) {
                            // goto LABEL_413;
                        }
                        v240 = v423.m256i_i64[1].length;
                        if ((v423.m256i_i32[6] >= v240) || (v423.m256i_i32[6] < 0)) {
                            // goto LABEL_401;
                        }
                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                        if (v434 >= 0xFF) {
                            v526 = *v423.m256i_i8;
                            *v423.m256i_i8 = v526;
                        } else {
                            v241 = v434 + 1;
                        }
                        v229 = v428 + 1;
                        v423.m256i_i32[4] = v428 + 1;
                        v423.m256i_i32[6] = 8;
                        v228 = 8 + 8;
                        v428 = v241;
                    } while (v228 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v423.m256i_i64[2] = new DESKeySpec();
                    if (v423.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v423.m256i_u64[2]) = *(v423.m256i_u64[1]);
                    v423.m256i_i64[1] = v423.m256i_i64[3];
                    v423.m256i_i64[2] = v423.m256i_i64[3];
                    v423.m256i_i64[3] = v423.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v423.m256i_i64[2] != 0) {
                        super.<init>(v423.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v423.m256i_i64[0] != 0) {
                            v423.m256i_i64[0] = v423.m256i_i64[0].generateSecret(v423.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v251 = new IvParameterSpec();
                            v423.m256i_i64[1] = v251;
                            if (v251 == 0) {
                                // goto LABEL_4;
                            }
                            v423.m256i_i64[2] = v251;
                            v423.m256i_i32[6] = 8;
                            v423.m256i_i64[3] = new byte[8];
                            if (v423.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v423.m256i_i64[2] != 0) {
                                super.<init>(v423.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v421 != 0) {
                                    v421.init(v422);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v421 = 4;
                                    v256 = new long[4];
                                    if (v256 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v421 = 0;
                                    if (((int)(NativeSupport.raw(23915, v453))) != 0) {
                                        // goto LABEL_271;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v259 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v453 = v259.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v261 = NewGlobalRef(v453);
                                    v258 = sub_46EF4360ED20(a1, 23915, v261);
                                    // label LABEL_271:
                                    v421 = sub_46EF4360F510(a1, v258);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v422 = 0;
                                    v423.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_274:
                                    v430 = v421;
                                    v428 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v258 != 0) {
                                        v421 = v258.substring(v422);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(23917, v452))) != 0) {
                                            // goto LABEL_282;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v276 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v452 = v276.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v278 = NewGlobalRef(v452);
                                        v275 = sub_46EF4360ED20(a1, 23917, v278);
                                        // label LABEL_282:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v421 != 0) {
                                            v421 = v421.getBytes(v275);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v422 = 0;
                                            v423.m256i_i64[0] = v421;
                                            v423.m256i_i32[2] = 0;
                                            if (v421 != 0) {
                                                if ((v423.m256i_i32[2] < v421.length) && (v423.m256i_i32[2] >= 0)) {
                                                    v282 = GetPrimitiveArrayCritical(v421, 0);
                                                    v423.m256i_i32[0] = *(v282 + v423.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v421, v282, 2);
                                                    v423.m256i_i64[0] = ((long)v423.m256i_u32[0]) << 56;
                                                    v423.m256i_i64[1] = v421;
                                                    v423.m256i_i32[4] = 1;
                                                    if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                        v284 = GetPrimitiveArrayCritical(v421, 0);
                                                        v423.m256i_i32[2] = *(v284 + v423.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v421, v284, 2);
                                                        v423.m256i_i64[2] = 2;
                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 48;
                                                        v423.m256i_i64[1] = v421;
                                                        if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                            v286 = GetPrimitiveArrayCritical(v421, 0);
                                                            v423.m256i_i32[2] = *(v286 + v423.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v421, v286, 2);
                                                            v423.m256i_i64[2] = 3;
                                                            v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 40;
                                                            v423.m256i_i64[1] = v421;
                                                            if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                v288 = GetPrimitiveArrayCritical(v421, 0);
                                                                v423.m256i_i32[2] = *(v288 + v423.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v421, v288, 2);
                                                                v423.m256i_i64[2] = 4;
                                                                v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 32;
                                                                v423.m256i_i64[1] = v421;
                                                                if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                    v290 = GetPrimitiveArrayCritical(v421, 0);
                                                                    v423.m256i_i32[2] = *(v290 + v423.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v421, v290, 2);
                                                                    v423.m256i_i64[2] = 5;
                                                                    v423.m256i_i64[0] = (int)(v423.m256i_i32[2] << 24);
                                                                    v423.m256i_i64[1] = v421;
                                                                    if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                        v292 = GetPrimitiveArrayCritical(v421, 0);
                                                                        v423.m256i_i32[2] = *(v292 + v423.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v421, v292, 2);
                                                                        v423.m256i_i64[2] = 6;
                                                                        v423.m256i_i64[0] = v423.m256i_u8[8] << 16;
                                                                        v423.m256i_i64[1] = v421;
                                                                        if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                            v294 = GetPrimitiveArrayCritical(v421, 0);
                                                                            v423.m256i_i32[2] = *(v294 + v423.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v421, v294, 2);
                                                                            v423.m256i_i64[2] = 7;
                                                                            v423.m256i_i64[0] = (int)(v423.m256i_i16[4] << 8);
                                                                            v423.m256i_i64[1] = v421;
                                                                            if ((v423.m256i_i32[4] < v421.length) && (v423.m256i_i32[4] >= 0)) {
                                                                                v296 = GetPrimitiveArrayCritical(v421, 0);
                                                                                v423.m256i_i32[2] = *(v296 + v423.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v421, v296, 2);
                                                                                v423.m256i_i64[0] = v423.m256i_u8[8];
                                                                                v423.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v423.m256i_u64[1]) = *v423.m256i_i8;
                                                                                v423.m256i_i64[0] = v423.m256i_i64[2];
                                                                                v423.m256i_i32[2] = 8;
                                                                                v298 = new byte[8];
                                                                                v423.m256i_i64[1] = v298;
                                                                                if (v298 != 0) {
                                                                                    v447 = 0 + 1;
                                                                                    while (1) {
                                                                                        v432 = v428;
                                                                                        v430 = v430;
                                                                                        v423.m256i_i64[2] = v298;
                                                                                        v423.m256i_i32[6] = 0;
                                                                                        v424 = (int)(SHIBYTE(v423.m256i_i64[1]));
                                                                                        if (v423.m256i_i32[6] >= v298.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v298, v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 1;
                                                                                        v424 = (int)(SBYTE6(v423.m256i_i64[1]));
                                                                                        v314 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v314) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 2;
                                                                                        v424 = (int)(SBYTE5(v423.m256i_i64[1]));
                                                                                        v316 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v316) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 3;
                                                                                        v318 = (int)(v423.m256i_i64[1] >>> 32);
                                                                                        v318 = SBYTE4(v423.m256i_i64[1]);
                                                                                        v319 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v319) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v318);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 4;
                                                                                        v321 = v423.m256i_i64[1] >> 24;
                                                                                        v321 = SBYTE3(v423.m256i_i64[1]);
                                                                                        v322 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v322) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v321);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 5;
                                                                                        v324 = v423.m256i_i64[1] >> 16;
                                                                                        v324 = SBYTE2(v423.m256i_i64[1]);
                                                                                        v325 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v325) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v324);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 6;
                                                                                        v327 = v423.m256i_i64[1] >> 8;
                                                                                        v327 = SBYTE1(v423.m256i_i64[1]);
                                                                                        v328 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v328) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v327);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 7;
                                                                                        v424 = (int)(((int)(v423.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v424 = (byte)v423.m256i_i64[1];
                                                                                        v330 = v423.m256i_i64[1].length;
                                                                                        if ((v423.m256i_i32[6] >= v330) || (v423.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v423.m256i_i64[1], v423.m256i_u32[6], 1, v424);
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v423.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v423.m256i_i64[1] = v423.m256i_i64[1].doFinal(v423.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v423.m256i_i32[4] = 0;
                                                                                        if (v423.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v334 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[4] >= v334) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[2] = *(v335 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v335, 2);
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u32[2]) << 56;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v423.m256i_i32[6] = 1;
                                                                                        v336 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v336) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v337 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v337, 2);
                                                                                        v423.m256i_i64[3] = 2;
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u8[16]) << 48;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v338 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v338) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v339 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v339, 2);
                                                                                        v423.m256i_i64[3] = 3;
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u8[16]) << 40;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v340 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v340) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v341 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v341, 2);
                                                                                        v423.m256i_i64[3] = 4;
                                                                                        v423.m256i_i64[1] = ((long)v423.m256i_u8[16]) << 32;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v342 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v342) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v343 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v343 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v343, 2);
                                                                                        v423.m256i_i64[3] = 5;
                                                                                        v423.m256i_i64[1] = (int)(v423.m256i_i32[4] << 24);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v344 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v344) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v345 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v345 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v345, 2);
                                                                                        v423.m256i_i64[3] = 6;
                                                                                        v423.m256i_i64[1] = v423.m256i_u8[16] << 16;
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v346 = v423.m256i_i64[1].length;
                                                                                        if (v423.m256i_i32[6] >= v346) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v347 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v347 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v347, 2);
                                                                                        v423.m256i_i64[3] = 7;
                                                                                        v423.m256i_i64[1] = (int)(v423.m256i_i16[8] << 8);
                                                                                        v423.m256i_i64[2] = v423.m256i_i64[1];
                                                                                        v348 = v423.m256i_i64[1].length;
                                                                                        if ((v423.m256i_i32[6] >= v348) || (v423.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v349 = GetPrimitiveArrayCritical(v423.m256i_i64[1], 0);
                                                                                        v423.m256i_i32[4] = *(v349 + v423.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v423.m256i_i64[1], v349, 2);
                                                                                        v423.m256i_i64[3] = 255;
                                                                                        v423.m256i_i64[1] = v423.m256i_u8[16];
                                                                                        *(v423.m256i_u64[1]) = *v423.m256i_i8;
                                                                                        v423.m256i_i64[0] = v423.m256i_i64[2];
                                                                                        if (v428 >= 0xFF) {
                                                                                        } else {
                                                                                            v350 = v428 + 1;
                                                                                        }
                                                                                        if (v423.m256i_i32[2] != 0) {
                                                                                            if (v256 == 0) {
                                                                                                // goto LABEL_413;
                                                                                            }
                                                                                            if ((((int)v422) >= v256.length) || (((int)v422) < 0)) {
                                                                                                // goto LABEL_401;
                                                                                            }
                                                                                            SetLongArrayRegion(v256, (int)v422, 1, v423.m256i_i64[0]);
                                                                                            v421 = v432;
                                                                                            v422 = v430;
                                                                                            if (((int)v432) < ((int)v430)) {
                                                                                                if (v350 == 255) {
                                                                                                } else {
                                                                                                    v399 = v350 + 1;
                                                                                                }
                                                                                                v422 = v432;
                                                                                                v403 = v432 + 8;
                                                                                                v423.m256i_i32[0] = v432 + 8;
                                                                                                // goto LABEL_274;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(23919, v451))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v368 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v451 = v368.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v370 = NewGlobalRef(v451);
                                                                                                v361 = sub_46EF4360ED20(a1, 23919, v370);
                                                                                            }
                                                                                            v421 = sub_46EF4360F510(a1, v361);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v421 == 0) {
                                                                                                // goto LABEL_413;
                                                                                            }
                                                                                            if ((((int)v361) >= v421.length) || (((int)v361) < 0)) {
                                                                                                // goto LABEL_401;
                                                                                            }
                                                                                            SetLongArrayRegion(v256, (int)v361, 1, v423.m256i_i64[0]);
                                                                                            v421 = v432;
                                                                                            v422 = v430;
                                                                                            if (((int)v432) >= ((int)v430)) {
                                                                                                pG.g = v256;
                                                                                                v412 = new ConcurrentHashMap();
                                                                                                if (v412 != 0) {
                                                                                                    if (v412 == 0) {
                                                                                                        // goto LABEL_413;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    pG.i = v412;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v350 == 255) {
                                                                                                // goto LABEL_365;
                                                                                            }
                                                                                            ++v350;
                                                                                        }
                                                                                        // label LABEL_365:
                                                                                        v429 = 0;
                                                                                        v430 = v430;
                                                                                        v422 = v432;
                                                                                        v433 = v432 + 8;
                                                                                        v423.m256i_i32[0] = v432 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v258 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v421 = v258.substring(v422);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(23920, v450))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v373 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v450 = v373.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v375 = NewGlobalRef(v450);
                                                                                            v372 = sub_46EF4360ED20(a1, 23920, v375);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v421 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v421 = v421.getBytes(v372);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v422 = v447;
                                                                                        v423.m256i_i64[0] = v421;
                                                                                        v423.m256i_i32[2] = 0;
                                                                                        if (v421 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        if (v423.m256i_i32[2] >= v421.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v378 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[0] = *(v378 + v423.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v378, 2);
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u32[0]) << 56;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        v423.m256i_i32[4] = 1;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v380 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v380 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v380, 2);
                                                                                        v423.m256i_i64[2] = 2;
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 48;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v382 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v382 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v382, 2);
                                                                                        v423.m256i_i64[2] = 3;
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 40;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v384 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v384 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v384, 2);
                                                                                        v423.m256i_i64[2] = 4;
                                                                                        v423.m256i_i64[0] = ((long)v423.m256i_u8[8]) << 32;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v386 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v386 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v386, 2);
                                                                                        v423.m256i_i64[2] = 5;
                                                                                        v423.m256i_i64[0] = (int)(v423.m256i_i32[2] << 24);
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v388 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v388 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v388, 2);
                                                                                        v423.m256i_i64[2] = 6;
                                                                                        v423.m256i_i64[0] = v423.m256i_u8[8] << 16;
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if (v423.m256i_i32[4] >= v421.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v423.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v390 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v390 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v390, 2);
                                                                                        v423.m256i_i64[2] = 7;
                                                                                        v423.m256i_i64[0] = (int)(v423.m256i_i16[4] << 8);
                                                                                        v423.m256i_i64[1] = v421;
                                                                                        if ((v423.m256i_i32[4] >= v421.length) || (v423.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v392 = GetPrimitiveArrayCritical(v421, 0);
                                                                                        v423.m256i_i32[2] = *(v392 + v423.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v421, v392, 2);
                                                                                        *v423.m256i_i8 = v423.m256i_u8[8] | ((int)v423.m256i_u64[0]);
                                                                                        *(v423.m256i_u64[1]) = *v423.m256i_i8;
                                                                                        v423.m256i_i64[0] = v423.m256i_i64[2];
                                                                                        v423.m256i_i32[2] = 8;
                                                                                        v423.m256i_i64[1] = new byte[8];
                                                                                        v447 = v447 + 1;
                                                                                        if (v423.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_401;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_413:
                    // label LABEL_414:
                    // goto LABEL_4;
                }
                // label LABEL_401:
                // goto LABEL_414;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
