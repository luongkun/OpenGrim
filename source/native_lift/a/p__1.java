package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/p
public class p {

    private String u; // Ljava/lang/String;
    private List e; // Ljava/util/List;
    private List Z; // Ljava/util/List;
    private List J; // Ljava/util/List;
    private List E; // Ljava/util/List;
    private List c; // Ljava/util/List;
    private List M; // Ljava/util/List;
    private List z; // Ljava/util/List;
    private List L; // Ljava/util/List;
    private List q; // Ljava/util/List;
    private List P; // Ljava/util/List;
    private List l; // Ljava/util/List;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    // native EA: 0x46ef3e6e0e30  (()Ljava/lang/String;)
    // lift confidence: high
    public String B() {
            return self.u;
    }

    // native EA: 0x46ef3e6e0f30  (()Ljava/util/List;)
    // lift confidence: high
    public List H() {
            return self.e;
    }

    // native EA: 0x46ef3e6e1030  (()Ljava/util/List;)
    // lift confidence: high
    public List b() {
            return self.Z;
    }

    // native EA: 0x46ef3e6e1130  (()Ljava/util/List;)
    // lift confidence: high
    public List W() {
            return self.J;
    }

    // native EA: 0x46ef3e6e1230  (()Ljava/util/List;)
    // lift confidence: high
    public List A() {
            return self.E;
    }

    // native EA: 0x46ef3e6e1330  (()Ljava/util/List;)
    // lift confidence: high
    public List V() {
            return self.c;
    }

    // native EA: 0x46ef3e6e1430  (()Ljava/util/List;)
    // lift confidence: high
    public List u() {
            return self.M;
    }

    // native EA: 0x46ef3e6e1530  (()Ljava/util/List;)
    // lift confidence: high
    public List K() {
            return self.z;
    }

    // native EA: 0x46ef3e6e1630  (()Ljava/util/List;)
    // lift confidence: high
    public List p() {
            return self.L;
    }

    // native EA: 0x46ef3e6e1730  (()Ljava/util/List;)
    // lift confidence: high
    public List a() {
            return self.q;
    }

    // native EA: 0x46ef3e6e1830  (()Ljava/util/List;)
    // lift confidence: high
    public List x() {
            return self.P;
    }

    // native EA: 0x46ef3e6e1930  (()Ljava/util/List;)
    // lift confidence: high
    public List d() {
            return self.l;
    }

    // native EA: 0x46ef3e6e1a30  ((Ljava/lang/String;)V)
    // lift confidence: high
    public void l(String arg0) {
        self.u = arg0;
    }

    // native EA: 0x46ef3e6e1b20  ((Ljava/util/List;)V)
    // lift confidence: high
    public void W(List arg0) {
        self.e = arg0;
    }

    // native EA: 0x46ef3e6e1c10  ((Ljava/util/List;)V)
    // lift confidence: high
    public void q(List arg0) {
        self.Z = arg0;
    }

    // native EA: 0x46ef3e6e1d00  ((Ljava/util/List;)V)
    // lift confidence: high
    public void G(List arg0) {
        self.J = arg0;
    }

    // native EA: 0x46ef3e6e1df0  ((Ljava/util/List;)V)
    // lift confidence: high
    public void S(List arg0) {
        self.E = arg0;
    }

    // native EA: 0x46ef3e6e1ee0  ((Ljava/util/List;)V)
    // lift confidence: high
    public void b(List arg0) {
        self.c = arg0;
    }

    // native EA: 0x46ef3e6e1fd0  ((Ljava/util/List;)V)
    // lift confidence: high
    public void U(List arg0) {
        self.M = arg0;
    }

    // native EA: 0x46ef3e6e20c0  ((Ljava/util/List;)V)
    // lift confidence: high
    public void u(List arg0) {
        self.z = arg0;
    }

    // native EA: 0x46ef3e6e21b0  ((Ljava/util/List;)V)
    // lift confidence: high
    public void h(List arg0) {
        self.L = arg0;
    }

    // native EA: 0x46ef3e6e22a0  ((Ljava/util/List;)V)
    // lift confidence: high
    public void d(List arg0) {
        self.q = arg0;
    }

    // native EA: 0x46ef3e6e2390  ((Ljava/util/List;)V)
    // lift confidence: high
    public void J(List arg0) {
        self.P = arg0;
    }

    // native EA: 0x46ef3e6e2480  ((Ljava/util/List;)V)
    // lift confidence: high
    public void o(List arg0) {
        self.l = arg0;
    }

    // native EA: 0x46ef3e6e2570  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x13, ExceptionCheck x290, ExceptionClear x46, ExceptionOccurred x121, GetStaticLongField x1, GetStaticObjectField x57, IsInstanceOf x57, IsSameObject x1, NewGlobalRef x28, NewObjectArray x106, NewStringUTF x56, SetObjectArrayElement x314, Throw x14, ThrowNew x27
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3e6f3e60  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean O(Object arg0) {
        if ((arg0 != 0) && (p.class != 0)) {
            arg0 instanceof p;
        }
            return arg0 instanceof p;
    }

    // native EA: 0x46ef3e6f3ec0  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: ExceptionCheck x526, ExceptionClear x72, ExceptionOccurred x234, GetStaticLongField x1, GetStaticObjectField x137, IsInstanceOf x67, NewGlobalRef x54, NewObjectArray x207, NewStringUTF x108, SetObjectArrayElement x565, Throw x15, ThrowNew x14
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef3e714da0  (()Ljava/lang/String;)
    // lift confidence: low
    public String toString() {
            long v35;
            long v37;
            long v43;
            long v48;
            long v58;
            long v60;
            long v66;
            long v68;
            long v72;
            long v76;
            long v80;
            long v82;
            long v84;
            long v91;
            long v96;
            long v106;
            long v108;
            long v112;
            long v114;
            long v118;
            long v122;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v152;
            long v154;
            long v158;
            long v160;
            long v164;
            long v168;
            long v172;
            long v174;
            long v176;
            long v183;
            long v188;
            long v198;
            long v200;
            long v204;
            long v206;
            long v210;
            long v214;
            long v218;
            long v220;
            long v222;
            long v229;
            long v234;
            long v244;
            long v246;
            long v250;
            long v252;
            long v256;
            long v260;
            long v264;
            long v266;
            long v268;
            long v275;
            long v280;
            long v290;
            long v292;
            long v296;
            long v298;
            long v302;
            long v306;
            long v310;
            long v312;
            long v314;
            long v321;
            long v326;
            long v336;
            long v338;
            long v342;
            long v344;
            long v348;
            long v352;
            long v356;
            long v358;
            long v360;
            long v367;
            long v372;
            long v382;
            long v384;
            long v388;
            long v390;
            long v394;
            long v398;
            long v402;
            long v404;
            long v406;
            long v413;
            long v418;
            long v428;
            long v430;
            long v434;
            long v436;
            long v440;
            long v444;
            long v448;
            long v450;
            long v452;
            long v459;
            long v464;
            long v474;
            long v476;
            long v480;
            long v482;
            long v486;
            long v490;
            long v494;
            long v496;
            long v498;
            long v505;
            long v510;
            long v520;
            long v522;
            long v526;
            long v528;
            long v532;
            long v536;
            long v540;
            long v542;
            long v544;
            long v551;
            long v556;
            long v566;
            long v568;
            long v572;
            long v574;
            long v578;
            long v582;
            long v586;
            long v587;
            long v589;
            long v591;
            long v593;
            long v596;
            long v606;
            long v613;
            long v615;
            long v618;
            long v622;
            long v624;
            long v628;
            long v655;
            long v657;
            long v659;
            long v660;
            long v661;
            long v662;
            long v663;
            long v664;
            long v665;
            long v666;
            long v667;
            long v668;
            long v669;
            long v670;
            long v671;
            long v672;
            long v673;
            long v674;
            long v675;
            long v676;
            long v677;
            long v678;
            long v679;
            long v680;
            long v681;
            long v682;
            long v684;

        if (self == 0) {
            // goto LABEL_555;
        }
        v659 = self.B();
        if (self == 0) {
            // goto LABEL_555;
        }
        v660 = self.H();
        v660 = String.valueOf(v660);
        if (self == 0) {
            // goto LABEL_555;
        }
        v661 = self.b();
        v661 = String.valueOf(v661);
        if (self == 0) {
            // goto LABEL_555;
        }
        v662 = self.W();
        v662 = String.valueOf(v662);
        if (self == 0) {
            // goto LABEL_555;
        }
        v663 = self.A();
        v663 = String.valueOf(v663);
        if (self == 0) {
            // goto LABEL_555;
        }
        v664 = self.V();
        v664 = String.valueOf(v664);
        if (self == 0) {
            // goto LABEL_555;
        }
        v665 = self.u();
        v665 = String.valueOf(v665);
        if (self == 0) {
            // goto LABEL_555;
        }
        v666 = self.K();
        v666 = String.valueOf(v666);
        if (self == 0) {
            // goto LABEL_555;
        }
        v667 = self.p();
        v667 = String.valueOf(v667);
        if (self == 0) {
            // goto LABEL_555;
        }
        v668 = self.a();
        v668 = String.valueOf(v668);
        if (self == 0) {
            // goto LABEL_555;
        }
        v669 = self.x();
        v669 = String.valueOf(v669);
        if (self != 0) {
            v670 = self.d();
            v670 = String.valueOf(v670);
            v659 = 17565;
            v657 = p.a ^ 0x5B1E724BACBE;
            v661 = p.a ^ 0x5B1E724BACBE;
            v660 = p.a ^ 0x7BAC4F200BA21B44;
            if (((int)(NativeSupport.raw(24098, v655))) == 0) {
                v35 = Object.lookup();
                return null;
                v37 = new Class[3];
                v37[0] = MethodHandles.Lookup.class;
                v37[1] = String.class;
                v37[2] = MethodType.class;
                v43 = MethodType.methodType();
                return null;
                v35.findStatic();
                v48 = new Class[2];
                v48[0] = Integer.TYPE;
                v48[1] = Long.TYPE;
                v58 = MethodType.methodType();
                v60 = new Object[3];
                v60[0] = v35;
                v60[1] = "t";
                v60[2] = v58;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v66 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24098, v66);
            }
            v68 = new Object[2];
            v72 = Integer.valueOf();
            v68[0] = v72;
            v76 = Long.valueOf();
            v68[1] = v76;
            v80 = InternalUtil.invokeSpread();
            v661 = 15118;
            v662 = p.a ^ 0x630F9D44CE5DE4DD;
            if (((int)(NativeSupport.raw(24100, v655))) == 0) {
                v82 = Object.lookup();
                return null;
                v84 = new Class[3];
                v84[0] = MethodHandles.Lookup.class;
                v84[1] = String.class;
                v84[2] = MethodType.class;
                v91 = MethodType.methodType();
                return null;
                v82.findStatic();
                return null;
                v96 = new Class[2];
                v96[0] = Integer.TYPE;
                v96[1] = Long.TYPE;
                v106 = MethodType.methodType();
                v108 = new Object[3];
                v108[0] = v82;
                v108[1] = "t";
                v108[2] = v106;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v112 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24100, v112);
            }
            v114 = new Object[2];
            v118 = Integer.valueOf();
            v114[0] = v118;
            v122 = Long.valueOf();
            v114[1] = v122;
            v126 = InternalUtil.invokeSpread();
            v663 = 12817;
            v664 = p.a ^ 0x555B7FD2E981EDC3;
            if (((int)(NativeSupport.raw(24102, v655))) == 0) {
                v128 = Object.lookup();
                return null;
                v130 = new Class[3];
                v130[0] = MethodHandles.Lookup.class;
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v137 = MethodType.methodType();
                return null;
                v128.findStatic();
                return null;
                v142 = new Class[2];
                v142[0] = Integer.TYPE;
                v142[1] = Long.TYPE;
                v152 = MethodType.methodType();
                v154 = new Object[3];
                v154[0] = v128;
                v154[1] = "t";
                v154[2] = v152;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v158 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24102, v158);
            }
            v160 = new Object[2];
            v164 = Integer.valueOf();
            v160[0] = v164;
            v168 = Long.valueOf();
            v160[1] = v168;
            v172 = InternalUtil.invokeSpread();
            v665 = 18700;
            v666 = p.a ^ 0x5FC1D6011D2A96D6;
            if (((int)(NativeSupport.raw(24104, v655))) == 0) {
                v174 = Object.lookup();
                return null;
                v176 = new Class[3];
                v176[0] = MethodHandles.Lookup.class;
                v176[1] = String.class;
                v176[2] = MethodType.class;
                v183 = MethodType.methodType();
                return null;
                v174.findStatic();
                return null;
                v188 = new Class[2];
                v188[0] = Integer.TYPE;
                v188[1] = Long.TYPE;
                v198 = MethodType.methodType();
                v200 = new Object[3];
                v200[0] = v174;
                v200[1] = "t";
                v200[2] = v198;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v204 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24104, v204);
            }
            v206 = new Object[2];
            v210 = Integer.valueOf();
            v206[0] = v210;
            v214 = Long.valueOf();
            v206[1] = v214;
            v218 = InternalUtil.invokeSpread();
            v667 = 25737;
            v668 = p.a ^ 0x34B57681E1373B59;
            if (((int)(NativeSupport.raw(24105, v655))) == 0) {
                v220 = Object.lookup();
                return null;
                v222 = new Class[3];
                v222[0] = MethodHandles.Lookup.class;
                v222[1] = String.class;
                v222[2] = MethodType.class;
                v229 = MethodType.methodType();
                return null;
                v220.findStatic();
                return null;
                v234 = new Class[2];
                v234[0] = Integer.TYPE;
                v234[1] = Long.TYPE;
                v244 = MethodType.methodType();
                v246 = new Object[3];
                v246[0] = v220;
                v246[1] = "t";
                v246[2] = v244;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v250 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24105, v250);
            }
            v252 = new Object[2];
            v256 = Integer.valueOf();
            v252[0] = v256;
            v260 = Long.valueOf();
            v252[1] = v260;
            v264 = InternalUtil.invokeSpread();
            v669 = 9069;
            v670 = p.a ^ 0x1648715CB9EF7CB8;
            if (((int)(NativeSupport.raw(24106, v655))) == 0) {
                v266 = Object.lookup();
                return null;
                v268 = new Class[3];
                v268[0] = MethodHandles.Lookup.class;
                v268[1] = String.class;
                v268[2] = MethodType.class;
                v275 = MethodType.methodType();
                return null;
                v266.findStatic();
                return null;
                v280 = new Class[2];
                v280[0] = Integer.TYPE;
                v280[1] = Long.TYPE;
                v290 = MethodType.methodType();
                v292 = new Object[3];
                v292[0] = v266;
                v292[1] = "t";
                v292[2] = v290;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v296 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24106, v296);
            }
            v298 = new Object[2];
            v302 = Integer.valueOf();
            v298[0] = v302;
            v306 = Long.valueOf();
            v298[1] = v306;
            v310 = InternalUtil.invokeSpread();
            v671 = 30939;
            v672 = p.a ^ 0x67F492E58A99A70F;
            if (((int)(NativeSupport.raw(24107, v655))) == 0) {
                v312 = Object.lookup();
                return null;
                v314 = new Class[3];
                v314[0] = MethodHandles.Lookup.class;
                v314[1] = String.class;
                v314[2] = MethodType.class;
                v321 = MethodType.methodType();
                return null;
                v312.findStatic();
                return null;
                v326 = new Class[2];
                v326[0] = Integer.TYPE;
                v326[1] = Long.TYPE;
                v336 = MethodType.methodType();
                v338 = new Object[3];
                v338[0] = v312;
                v338[1] = "t";
                v338[2] = v336;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v342 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24107, v342);
            }
            v344 = new Object[2];
            v348 = Integer.valueOf();
            v344[0] = v348;
            v352 = Long.valueOf();
            v344[1] = v352;
            v356 = InternalUtil.invokeSpread();
            v673 = 29434;
            v674 = p.a ^ 0x7E47072921312D2C;
            if (((int)(NativeSupport.raw(24109, v655))) == 0) {
                v358 = Object.lookup();
                return null;
                v360 = new Class[3];
                v360[0] = MethodHandles.Lookup.class;
                v360[1] = String.class;
                v360[2] = MethodType.class;
                v367 = MethodType.methodType();
                return null;
                v358.findStatic();
                return null;
                v372 = new Class[2];
                v372[0] = Integer.TYPE;
                v372[1] = Long.TYPE;
                v382 = MethodType.methodType();
                v384 = new Object[3];
                v384[0] = v358;
                v384[1] = "t";
                v384[2] = v382;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v388 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24109, v388);
            }
            v390 = new Object[2];
            v394 = Integer.valueOf();
            v390[0] = v394;
            v398 = Long.valueOf();
            v390[1] = v398;
            v402 = InternalUtil.invokeSpread();
            v675 = 21898;
            v676 = p.a ^ 0x759CB27075498A51;
            if (((int)(NativeSupport.raw(24110, v655))) == 0) {
                v404 = Object.lookup();
                return null;
                v406 = new Class[3];
                v406[0] = MethodHandles.Lookup.class;
                v406[1] = String.class;
                v406[2] = MethodType.class;
                v413 = MethodType.methodType();
                return null;
                v404.findStatic();
                return null;
                v418 = new Class[2];
                v418[0] = Integer.TYPE;
                v418[1] = Long.TYPE;
                v428 = MethodType.methodType();
                v430 = new Object[3];
                v430[0] = v404;
                v430[1] = "t";
                v430[2] = v428;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v434 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24110, v434);
            }
            v436 = new Object[2];
            v440 = Integer.valueOf();
            v436[0] = v440;
            v444 = Long.valueOf();
            v436[1] = v444;
            v448 = InternalUtil.invokeSpread();
            v677 = 18667;
            v678 = p.a ^ 0x5F4712398C39973C;
            if (((int)(NativeSupport.raw(24111, v655))) == 0) {
                v450 = Object.lookup();
                return null;
                v452 = new Class[3];
                v452[0] = MethodHandles.Lookup.class;
                v452[1] = String.class;
                v452[2] = MethodType.class;
                v459 = MethodType.methodType();
                return null;
                v450.findStatic();
                return null;
                v464 = new Class[2];
                v464[0] = Integer.TYPE;
                v464[1] = Long.TYPE;
                v474 = MethodType.methodType();
                v476 = new Object[3];
                v476[0] = v450;
                v476[1] = "t";
                v476[2] = v474;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v480 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24111, v480);
            }
            v482 = new Object[2];
            v486 = Integer.valueOf();
            v482[0] = v486;
            v490 = Long.valueOf();
            v482[1] = v490;
            v494 = InternalUtil.invokeSpread();
            v679 = 320;
            v680 = p.a ^ 0x59F6C713B1F7DE91;
            if (((int)(NativeSupport.raw(24113, v655))) == 0) {
                v496 = Object.lookup();
                return null;
                v498 = new Class[3];
                v498[0] = MethodHandles.Lookup.class;
                v498[1] = String.class;
                v498[2] = MethodType.class;
                v505 = MethodType.methodType();
                return null;
                v496.findStatic();
                return null;
                v510 = new Class[2];
                v510[0] = Integer.TYPE;
                v510[1] = Long.TYPE;
                v520 = MethodType.methodType();
                v522 = new Object[3];
                v522[0] = v496;
                v522[1] = "t";
                v522[2] = v520;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v526 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24113, v526);
            }
            v528 = new Object[2];
            v532 = Integer.valueOf();
            v528[0] = v532;
            v536 = Long.valueOf();
            v528[1] = v536;
            v540 = InternalUtil.invokeSpread();
            v681 = 1803;
            v682 = p.a ^ 0x643A208ED98FD8D3;
            if (((int)(NativeSupport.raw(24114, v655))) == 0) {
                v542 = Object.lookup();
                return null;
                v544 = new Class[3];
                v544[0] = MethodHandles.Lookup.class;
                v544[1] = String.class;
                v544[2] = MethodType.class;
                v551 = MethodType.methodType();
                return null;
                v542.findStatic();
                return null;
                v556 = new Class[2];
                v556[0] = Integer.TYPE;
                v556[1] = Long.TYPE;
                v566 = MethodType.methodType();
                v568 = new Object[3];
                v568[0] = v542;
                v568[1] = "t";
                v568[2] = v566;
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v572 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24114, v572);
            }
            v574 = new Object[2];
            v578 = Integer.valueOf();
            v574[0] = v578;
            v582 = Long.valueOf();
            v574[1] = v582;
            v586 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(24115, v684))) != 0) {
            } else {
                __rdtsc();
                v589 = NativeSupport.newString(&41);
                v684 = v589.intern();
                v591 = NewGlobalRef(v684);
                v587 = sub_46EF4360ED20(env, 24115, v591);
            }
            if (((int)(NativeSupport.raw(24116, v655))) == 0) {
                v593 = Object.lookup();
                return null;
                v596 = new Class[5];
                v596[0] = MethodHandles.Lookup.class;
                v596[1] = String.class;
                v596[2] = MethodType.class;
                v596[3] = String.class;
                v596[4] = Object[].class;
                v606 = MethodType.methodType();
                return null;
                v593.findStatic();
                v613 = new Class[25];
                v613[0] = String.class;
                v613[1] = String.class;
                v613[2] = String.class;
                v613[3] = String.class;
                v613[4] = String.class;
                v613[5] = String.class;
                v613[6] = String.class;
                v613[7] = String.class;
                v613[8] = String.class;
                v613[9] = String.class;
                v613[10] = String.class;
                v613[11] = String.class;
                v613[12] = String.class;
                v613[13] = String.class;
                v613[14] = String.class;
                v613[15] = String.class;
                v613[16] = String.class;
                v613[17] = String.class;
                v613[18] = String.class;
                v613[19] = String.class;
                v613[20] = String.class;
                v613[21] = String.class;
                v613[22] = String.class;
                v613[23] = String.class;
                v613[24] = String.class;
                v615 = MethodType.methodType();
                v618 = new Object[4];
                v618[0] = v593;
                v618[1] = "makeConcatWithConstants";
                v618[2] = v615;
                v618[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v655 = InternalUtil.invokeMethodHandle();
                v655 = InternalUtil.spreadOf();
                v622 = NewGlobalRef(v655);
                v655 = sub_46EF4360ED20(env, 24116, v622);
            }
            v624 = new Object[25];
            v624[0] = v80;
            v624[1] = v659;
            v624[2] = v126;
            v624[3] = v660;
            v624[4] = v172;
            v624[5] = v661;
            v624[6] = v218;
            v624[7] = v662;
            v624[8] = v264;
            v624[9] = v663;
            v624[10] = v310;
            v624[11] = v664;
            v624[12] = v356;
            v624[13] = v665;
            v624[14] = v402;
            v624[15] = v666;
            v624[16] = v448;
            v624[17] = v667;
            v624[18] = v494;
            v624[19] = v668;
            v624[20] = v540;
            v624[21] = v669;
            v624[22] = v586;
            v624[23] = v670;
            v624[24] = v587;
            v628 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_555:
        }
    }

    public p() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e71d310  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e71d320  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3e71dc10  ((IJ)Ljava/lang/String;)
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
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4B0C;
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
        if (p.class == 0) {
            // goto LABEL_186;
        }
        if (p.d == 0) {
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
        if (p.d == 0) {
            // goto LABEL_183;
        }
        v129 = p.d.get(v9);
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
        if (p.class == 0) {
            // goto LABEL_23;
        }
        if (p.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (p.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, p.class, p.f);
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
        if (((int)(NativeSupport.raw(24126, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 24126, v84);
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
        if (((int)(NativeSupport.raw(24129, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 24129, v108);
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
                    v129 = NativeSupport.raw(a1, p.class, p.f);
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
                                    if (p.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= p.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(24136, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 24136, v112);
                                    }
                                    if (p.b[0] == 0) {
                                        break;
                                    }
                                    v129 = p.b[0].getBytes(v106);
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
                                    v129 = p.a(v129);
                                    if (p.d == 0) {
                                        break;
                                    }
                                    v129 = p.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(24132, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&3080289);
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
                v30 = sub_46EF4360ED20(a1, 24132, v58);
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

    // native EA: 0x46ef3e71f940  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3e71fa40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = p.a(v67);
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

    // native EA: 0x46ef3e720580  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (p.class == 0) {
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
        if (p.class == 0) {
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
        if (((int)(NativeSupport.raw(24148, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&3080289);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 24148, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(24150, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 24150, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(24151, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 24151, v82);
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
            super.<init>(v89, p.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3e721730  ((IJ)I)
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
            long v162;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x106B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (p.h == 0) {
            // goto LABEL_206;
        }
        v158 = p.h.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v162 = 56;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v162 = 48;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v162 = 40;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v162 = 32;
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
        v162 = 24;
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
        v162 = 16;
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
        v162 = 8;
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
        if (p.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= p.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(p.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(p.g, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v162 = 56;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v162 = 48;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v162 = 40;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v162 = 32;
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
        v162 = 24;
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
        v162 = 16;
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
        v162 = 8;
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
        if (p.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = p.i.get(v158);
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
            if (((int)(NativeSupport.raw(24158, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 24158, v119);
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
            if (((int)(NativeSupport.raw(24162, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 24162, v125);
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
                        if (((int)(NativeSupport.raw(24167, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&3080289);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 24167, v155);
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
            v162 = 8;
            v162 = new byte[8];
            if (v162 == 0) {
                // goto LABEL_185;
            }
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
            super.<init>(v162);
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
            if (p.class == 0) {
                // goto LABEL_185;
            }
            if (p.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (p.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, p.class, p.i);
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
        v162 = 2;
        if ((((int)v162) >= v112.length) || (((int)v162) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        v161 = v112[v162];
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v161 instanceof IvParameterSpec;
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
        if (p.h == 0) {
            // goto LABEL_206;
        }
        v158 = p.h.putIfAbsent(v9);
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

    // native EA: 0x46ef3e723a00  ((IJIIJ)I)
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

    // native EA: 0x46ef3e723ad0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = p.b(v73);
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

    // native EA: 0x46ef3e7246d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (p.class == 0) {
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
        if (((int)(NativeSupport.raw(24180, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&3080289);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 24180, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(24181, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 24181, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(24182, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 24182, v86);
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

    // native EA: 0x46ef3e725940  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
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
        if (p.class == 0) {
            // goto LABEL_138;
        }
        if (p.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= p.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (p.k[0] != 0) {
            // goto LABEL_7;
        }
        if (p.class == 0) {
            // goto LABEL_138;
        }
        if (p.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (p.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= p.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((p.j[0] != 0) && ((p.j[0] instanceof String) != 0)) {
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
                    v62 = ((-1) + ((v5 >> 35) & 0x7F)) + ((((-1) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = p.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (p.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = p.j[0].toCharArray();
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
                        if (p.class == 0) {
                            break;
                        }
                        if (p.k == 0) {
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
                        if (p.k == 0) {
                            // goto LABEL_135;
                        }
                        p.k[(int)v6] = v50;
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

    // native EA: 0x46ef3e726800  (()V)
    // lift confidence: low
    private static void c() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v98 = new Object[3];
            Object[] v100 = new Object[4];
            Object[] v102 = new Object[5];
            Object[] v105 = new Object[5];
            Object[] v108 = new Object[5];
            Object[] v110 = new Object[8];
            Object[] v113 = new Object[4];
            Object[] v114 = new Object[8];

        if (((int)(NativeSupport.raw(24193, v80))) != 0) {
            if (p.j == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x4A000C007F0031);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 24193, v33);
            if (p.j == 0) {
                // goto LABEL_59;
            }
        }
        p.j[0] = v80;
        p.j[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(24194, v79))) != 0) {
            if (p.k == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 24194, v37);
            if (p.k == 0) {
                // goto LABEL_59;
            }
        }
        p.k[1] = v79;
        p.j[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(24196, v78))) != 0) {
            if (p.k != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(stack);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 24196, v40);
            if (p.k != 0) {
                // label LABEL_27:
                p.k[2] = v78;
                if (((int)(NativeSupport.raw(24198, v77))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&917558);
                    v77 = v41.intern();
                    v43 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 24198, v43);
                }
                p.j[3] = v77;
                if (((int)(NativeSupport.raw(24199, v76))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x8001B00400074);
                    v76 = v44.intern();
                    v46 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 24199, v46);
                }
                p.j[4] = v76;
                if (((int)(NativeSupport.raw(24201, v75))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x64002B0044005D);
                    v75 = v47.intern();
                    v49 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 24201, v49);
                }
                p.j[5] = v75;
                if (((int)(NativeSupport.raw(24202, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v74 = v50.intern();
                    v52 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 24202, v52);
                }
                p.j[6] = v74;
                if (((int)(NativeSupport.raw(24204, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 24204, v55);
                }
                p.j[7] = v73;
                if (((int)(NativeSupport.raw(24207, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 24207, v58);
                }
                p.j[8] = v72;
                if (((int)(NativeSupport.raw(24208, v71))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 24208, v61);
                }
                p.j[9] = v71;
                if (((int)(NativeSupport.raw(24210, v70))) != 0) {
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
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 24210, v64);
                }
                p.j[10] = v70;
                if (((int)(NativeSupport.raw(24213, v69))) != 0) {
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
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 24213, v67);
                }
                p.j[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef3e727d60  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class b(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = p.a(arg0);
        v54 = v53;
        if (p.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= p.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((p.j[0] == 0) || (v15 = p.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((p.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (p.class == 0) {
            // goto LABEL_41;
        }
        if (p.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (p.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, p.class, p.k);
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
        if (p.class == 0) {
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
        if (p.class == 0) {
            // goto LABEL_41;
        }
        if (p.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, p.class, p.j);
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

    // native EA: 0x46ef3e728540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field a(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3e7289c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (p.class == 0) {
            // goto LABEL_4;
        }
        if (p.a == 0) {
            // goto LABEL_4;
        }
        v30 = p.a(arg0);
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
                if (p.class == 0) {
                    // goto LABEL_4;
                }
                if (p.b == 0) {
                    // goto LABEL_4;
                }
                v30 = p.b(v30);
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

    // native EA: 0x46ef3e728da0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(long arg0, long arg1) {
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

        if (p.class == 0) {
            // goto LABEL_4;
        }
        if (p.a == 0) {
            // goto LABEL_4;
        }
        v150 = p.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (p.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= p.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (p.j[0] != 0) {
            v16 = p.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (p.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (p.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < p.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (p.k[0] != 0) {
                        v150 = p.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (p.k[0] != 0) {
                            v150 = p.k[0].substring(v151);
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
                            if (p.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = p.b(v150);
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
                            if (p.k[0] != 0) {
                                v150 = p.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (p.k[0] != 0) {
                                    v150 = p.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (p.k[0] != 0) {
                                        v150 = p.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = p.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (p.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = p.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (p.j == 0) {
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
                                                if (p.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                p.j[(int)v151] = v124;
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
                                                        if (p.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (p.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = p.b(v150);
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
                                            if (p.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24227, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 24227, v94);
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
                                                if (((int)(NativeSupport.raw(24230, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 24230, v148);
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
                                            if (p.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = p.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = p.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (p.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (p.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = p.b(&0x193ECED3B2DE6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = p.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (p.class == 0) {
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
        v108 = p.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (p.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = p.j[0].getKey();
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

    // native EA: 0x46ef3e72ad80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3e72b500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (p.class == 0) {
            // goto LABEL_4;
        }
        if (p.a == 0) {
            // goto LABEL_4;
        }
        v37 = p.a(arg0);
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
                if (p.class == 0) {
                    // goto LABEL_4;
                }
                if (p.b == 0) {
                    // goto LABEL_4;
                }
                v37 = p.b(v37);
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

    // native EA: 0x46ef3e72b960  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(long arg0, long arg1) {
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

        if (p.class == 0) {
            // goto LABEL_4;
        }
        if (p.a == 0) {
            // goto LABEL_4;
        }
        v315 = p.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (p.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= p.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((p.j[0] == 0) || (v16 = p.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = p.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (p.j[0] != 0) {
                v315 = p.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (p.class == 0) {
            // goto LABEL_4;
        }
        if (p.b == 0) {
            // goto LABEL_4;
        }
        v315 = p.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (p.class == 0) {
                    // goto LABEL_4;
                }
                if (p.b == 0) {
                    // goto LABEL_4;
                }
                v315 = p.b(v315);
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
        if (p.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (p.a == 0) {
                // goto LABEL_4;
            }
            v315 = p.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(24240, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 24240, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = p.b(&0x193ECED3B2DE6);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (p.class == 0) {
                                // goto LABEL_4;
                            }
                            if (p.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = p.b(v315);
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
                        if (p.j == 0) {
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
                        if (p.j == 0) {
                            // goto LABEL_289;
                        }
                        p.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(24242, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 24242, v172);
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
                        if (((int)(NativeSupport.raw(24243, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 24243, v197);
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
                        if (p.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p.j[0].getName();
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
                        if (p.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = p.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(24246, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 24246, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (p.class == 0) {
                            // goto LABEL_4;
                        }
                        if (p.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = p.b(&0x193ECED3B2DE6);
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
            if (p.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3e72ee80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v15;
            long v19;
            long v20;
            long v24;
            long v27;
            long v34;
            long v39;
            long v45;
            long v46;
            long v49;
            byte v53;
            long v66;
            byte v70;
            long v90;
            long v92;
            long v93;
            long v95;
            long v101;
            long v105;
            long v108;
            long v110;
            long v111;
            long v113;
            long v119;
            long v123;
            long v129;
            long v133;
            long v138;
            long v139;
            long v140;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;

        v139 = 0;
        v138 = arg2.charAt(v139);
        if (((int)v138) <= 200) {
            if ((((int)v138) != 112) && (((int)v138) != 162)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 254) || (((int)v138) == 201)) {
            // label LABEL_11:
            if (p.class == 0) {
                // goto LABEL_22;
            }
            if (p.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (p.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, p.class, p.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (p.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, p.class, p.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (p.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, p.class, p.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            if (v138 == 0) {
                // label LABEL_197:
                // label LABEL_198:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_17;
                // label LABEL_200:
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_198;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_17;
            }
            v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v53 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_17;
                }
                if (self.getValue == 0) {
                    // goto LABEL_17;
                }
                if (v138 == 0) {
                    // goto LABEL_197;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_17;
                }
                if (Class.class == 0) {
                    // goto LABEL_17;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_17;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_17;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_17;
                    }
                    if (v138 == 0) {
                        // goto LABEL_197;
                    }
                    v138 = v138.getType();
                    switch (v138) {
                        case 112:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 162:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 201:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        default:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                    }
                    v138 = arg0.findStaticSetter(v138);
                    // goto LABEL_179;
                    // goto LABEL_17;
                    // goto LABEL_197;
                    // label LABEL_17:
                    v20 = NativeSupport.exceptionOccurred();
                    // label LABEL_201:
                    v27 = env;
                    if (Exception.class == 0) {
                        // goto LABEL_226;
                    }
                    if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                        // goto LABEL_26;
                    }
                    // label LABEL_227:
                    v105 = env;
                    // label LABEL_228:
                    NativeSupport.raw(a1, v20);
                    return null;
                }
        }
            // goto LABEL_198;
        }
        // label LABEL_18:
        if (p.class == 0) {
            // goto LABEL_22;
        }
        if (p.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, p.class, p.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (p.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, p.class, p.j);
        if (NativeSupport.hasException()) {
            // label LABEL_51:
            v46 = NativeSupport.exceptionOccurred();
            // label LABEL_223:
            v27 = env;
            if (Exception.class == 0) {
                // goto LABEL_226;
            }
            if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                // goto LABEL_27;
            }
            // goto LABEL_227;
        }
        v66 = env;
        if (p.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, p.class, p.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (v46 != 0) {
            if ((((int)v139) >= v46.length) || (((int)v139) < 0)) {
                // goto LABEL_220;
            }
            v138 = v46[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_51;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getValue == 0) {
                    // goto LABEL_51;
                }
                if (v138 == 0) {
                    // goto LABEL_219;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (Class.class == 0) {
                    // goto LABEL_51;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_51;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_51;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_51;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_51;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_51;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                if (v138 == 111) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 36) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_51;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_51;
                                }
                                v138 = arg0.findSpecial(v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_51;
                                }
                                // label LABEL_179:
                                if (arg3 != 0) {
                                    v139 = arg3.parameterCount();
                                    v139 = v139 - 2;
                                    v140 = 2;
                                    v119 = new Class[(int)v140];
                                    if (v119 != 0) {
                                        v142 = 0;
                                        v123 = env;
                                        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v119[(int)v142] = v143;
                                        v142 = 1;
                                        v119[(int)v142] = Long.TYPE;
                                        v129 = env;
                                        if (dropArguments == 0) {
                                            v133 = NativeSupport.raw(a1);
                                            // goto LABEL_207;
                                        }
                                        v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                                        return null;
                                        // goto LABEL_206;
                                        // label LABEL_210:
                                        v133 = NativeSupport.raw(a1);
                                        // goto LABEL_207;
                                    }
                                } else {
                                    v123 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_210;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // label LABEL_206:
                                v133 = NativeSupport.exceptionOccurred();
                                // label LABEL_207:
                                v27 = env;
                                if (Exception.class == 0) {
                                    // goto LABEL_226;
                                }
                                if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                    // goto LABEL_27;
                                }
                                // goto LABEL_227;
                                // goto LABEL_219;
                                // label LABEL_109:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_223;
                            }
                        }
                    }
                    // goto LABEL_219;
                }
        }
            // goto LABEL_220;
        }
        // label LABEL_219:
        // label LABEL_220:
        v45 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_51;
        // label LABEL_222:
        v46 = NativeSupport.raw(a1);
        // goto LABEL_223;
        // label LABEL_48:
        v24 = NativeSupport.raw(a1);
        // label LABEL_23:
        v27 = env;
        if (Exception.class == 0) {
            // label LABEL_226:
            NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_227;
        }
        // label LABEL_26:
        // label LABEL_27:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_159;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(24257, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 24257, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(24260, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 24260, v110);
                }
                // goto LABEL_132;
            }
        }
        if (v93 == 0) {
            // goto LABEL_159;
        }
        v139 = v93.toString();
        // label LABEL_132:
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(24261, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 24261, v113);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_159;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_159;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_228;
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef3e730ca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = p.a(arg0);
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

    // native EA: 0x46ef3e731320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (p.class == 0) {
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
        if (p.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(24266, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 24266, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(24267, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 24267, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(24268, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 24268, v79);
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
            super.<init>(v86, p.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e7324e0  (()V)
    // lift confidence: low
    private static void _1c512b7445d245bbd950417784276528() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v84;
            int v88;
            long v89;
            int v93;
            long v99;
            long v100;
            long v102;
            long v111;
            int v113;
            int v116;
            int v117;
            int v124;
            long v125;
            long v127;
            int v130;
            long v131;
            int v136;
            long v143;
            long v150;
            long v155;
            long v156;
            long v158;
            long v163;
            long v164;
            long v166;
            long v170;
            long v174;
            int v175;
            long v183;
            int v186;
            int v187;
            long v197;
            long v202;
            long v204;
            long v205;
            long v207;
            int v209;
            int v214;
            long v218;
            long v219;
            long v221;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            int v245;
            int v247;
            long v249;
            int v250;
            long v252;
            int v253;
            long v255;
            int v256;
            long v258;
            int v259;
            int v261;
            int v265;
            long v266;
            int v267;
            long v268;
            int v269;
            long v270;
            int v271;
            long v272;
            int v273;
            long v274;
            int v275;
            long v276;
            int v277;
            long v278;
            int v279;
            long v280;
            int v288;
            int v296;
            long v305;
            long v312;
            long v313;
            long v314;
            long v315;
            long v318;
            long v319;
            long v320;
            long v334;
            long v335;
            long v336;
            long v337;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            int v401;
            int v404;
            Object[] v405 = new Object[2];
            Object[] v407 = new Object[2];
            Object[] v409 = new Object[4];
            Object[] v411 = new Object[4];
            Object[] v412 = new Object[6];
            Object[] v413 = new Object[18];
            Object[] v415 = new Object[78];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v312 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v312 == 0) {
            // goto LABEL_325;
        }
        v312 = v312.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.jw == 0) {
            // goto LABEL_4;
        }
        v312 = odd.jw(v312);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p.class == 0) {
            // goto LABEL_4;
        }
        if (p.a == 0) {
            // goto LABEL_4;
        }
        p.a = v312;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v312 = 12;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v312 = new Object[(int)v312];
        if (v312 == 0) {
            // goto LABEL_4;
        }
        if (p.j == 0) {
            // goto LABEL_4;
        }
        p.j = v312;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v312 = 12;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v312 = new String[(int)v312];
        if (v312 == 0) {
            // goto LABEL_4;
        }
        if (p.k == 0) {
            // goto LABEL_4;
        }
        p.k = v312;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p.c == 0) {
            // goto LABEL_4;
        }
        p.c();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v314.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_325;
        }
        super.<init>(v314);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p.class == 0) {
            // goto LABEL_4;
        }
        if (p.f == 0) {
            // goto LABEL_4;
        }
        p.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (p.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = p.a ^ 0xB7CB96A5B43;
        if (((int)(NativeSupport.raw(24280, v348))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v348 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v348);
            v31 = sub_46EF4360ED20(env, 24280, v51);
        }
        v312 = Cipher.getInstance(v31);
        v313 = (int)(((int)(v312 >>> 32)) >>> 32);
        v313 = 2;
        if (((int)(NativeSupport.raw(24281, v347))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v347 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v347);
            v36 = sub_46EF4360ED20(env, 24281, v54);
        }
        v314.m256i_i64[0] = v36;
        v314.m256i_i64[0] = SecretKeyFactory.getInstance(v314);
        v314.m256i_i32[2] = 8;
        v40 = new byte[8];
        v314.m256i_i64[1] = v40;
        if (v40 != 0) {
            v314.m256i_i64[2] = v40;
            v314.m256i_i32[6] = 0;
            v42 = HIBYTE(p.a);
            v315 = (int)(((int)(v42 >>> 32)) >>> 32);
            v336 = (byte)v42;
            v315 = (byte)v42;
            if ((v314.m256i_i32[6] >= v40.length) || (v314.m256i_i32[6] < 0)) {
                // label LABEL_313:
                // goto LABEL_326;
            }
            NativeSupport.setByteArrayRegion(v40, v314.m256i_u32[6], 1, v315);
            while (1) {
                v314.m256i_i64[2] = v314.m256i_i64[1];
                v314.m256i_i32[6] = 1;
                v315 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v314.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v314.m256i_i64[1].length;
                if ((v314.m256i_i32[6] >= v58) || (v314.m256i_i32[6] < 0)) {
                    // goto LABEL_313;
                }
                NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v315);
                if (0 >= 0xFF) {
                    v404 = *v314.m256i_i8;
                    *v314.m256i_i8 = v404;
                } else {
                    v56 = 0 + 1;
                }
                v314.m256i_i32[4] = ++v46;
                v314.m256i_i32[6] = 8;
                if (8 == 64) {
                    v314.m256i_i64[2] = new DESKeySpec();
                    if (v314.m256i_i64[2] != 0) {
                        *(v314.m256i_u64[2]) = *(v314.m256i_u64[1]);
                        v314.m256i_i64[1] = v314.m256i_i64[3];
                        v314.m256i_i64[2] = v314.m256i_i64[3];
                        v314.m256i_i64[3] = v314.m256i_i64[2];
                        if (v314.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v314.m256i_u64[3]);
                        if (v314.m256i_i64[0] == 0) {
                            break;
                        }
                        v314.m256i_i64[0] = v314.m256i_i64[0].generateSecret(v314.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v314.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v314.m256i_i64[2] = v65;
                            v314.m256i_i32[6] = 8;
                            v314.m256i_i64[3] = new byte[8];
                            if (v314.m256i_i64[3] != 0) {
                                if (v314.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v314.m256i_u64[3]);
                                if (v312 == 0) {
                                    break;
                                }
                                v312.init(v313);
                                v312 = 12;
                                v72 = new String[(int)v312];
                                if (v72 != 0) {
                                    v312 = 0;
                                    if (((int)(NativeSupport.raw(24284, v346))) != 0) {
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
                                        v75 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v346 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v346);
                                        v74 = sub_46EF4360ED20(env, 24284, v77);
                                    }
                                    v312 = sub_46EF4360F510(env, v74);
                                    // label LABEL_95:
                                    v318 = v56;
                                    v88 = (-1) + 1;
                                    v313 = (-1) + 1;
                                    v89 = (int)(((int)(v313 >>> 32)) >>> 32);
                                    v314.m256i_i32[2] = 32;
                                    v89 = (32 + (-1)) + 1;
                                    v314.m256i_i64[0] = v89;
                                    if (v74 == 0) {
                                        break;
                                    }
                                    v312 = v74.substring(v313);
                                    while (1) {
                                        v320 = v318;
                                        v334 = v312;
                                        v313 = -1;
                                        if (((int)(NativeSupport.raw(24301, v344))) != 0) {
                                        } else {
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
                                            v344 = v100.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v102 = NewGlobalRef(v344);
                                            v99 = sub_46EF4360ED20(env, 24301, v102);
                                        }
                                        v314.m256i_i64[0] = v99;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v312 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v313 = v312.getBytes(v314);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v314.m256i_i64[0] = v313;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v312 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v313 = v312.doFinal(v314);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (p.class == 0) {
                                            break;
                                        }
                                        if (p.a == 0) {
                                            break;
                                        }
                                        v313 = p.a(v313);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v313 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v313 = v313.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v320) >= 0xFF) {
                                            v111 = v313;
                                        } else {
                                            v113 = v320 + 1;
                                        }
                                        v335 = v113;
                                        v314.m256i_i32[0] = 0;
                                        v314.m256i_i64[0] = v313;
                                        if (((int)v111) != 0) {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v312 = v88 + 32;
                                            v116 = v88 + 32;
                                            v313 = __PAIR64__((int)(v312 >>> 32), v334);
                                            if ((v88 + 32) < ((int)v334)) {
                                                v313 = v116;
                                                if (v74 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                v312 = v74.charAt(v313);
                                                v136 = 0 + 1;
                                                v81 = v335 + 1;
                                                v84 = 0 + 1;
                                                if (((int)v335) == 255) {
                                                }
                                                // goto LABEL_95;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24297, v345))) != 0) {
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
                                                v125 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v345 = v125.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v127 = NewGlobalRef(v345);
                                                v74 = sub_46EF4360ED20(env, 24297, v127);
                                            }
                                            v312 = sub_46EF4360F510(env, v74);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v312 = v88 + 32;
                                            v117 = v88 + 32;
                                            v313 = __PAIR64__((int)(v312 >>> 32), v334);
                                            if ((v88 + 32) >= ((int)v334)) {
                                                if (p.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (p.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                p.b = v72;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v143 = new ConcurrentHashMap();
                                                if (v143 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v143 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (p.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (p.d == 0) {
                                                    // goto LABEL_4;
                                                }
                                                p.d = v143;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (HashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = new HashMap();
                                                if (v150 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v314.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v150 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>(v314);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (p.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (p.i == 0) {
                                                    // goto LABEL_4;
                                                }
                                                p.i = v150;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(24305, v343))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v156 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v343 = v156.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v158 = NewGlobalRef(v343);
                                                    v155 = sub_46EF4360ED20(env, 24305, v158);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v312 = Cipher.getInstance(v155);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v313 = (int)(((int)(v312 >>> 32)) >>> 32);
                                                v313 = 2;
                                                if (((int)(NativeSupport.raw(24306, v342))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v164 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v342 = v164.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v166 = NewGlobalRef(v342);
                                                    v163 = sub_46EF4360ED20(env, 24306, v166);
                                                }
                                                v314.m256i_i64[0] = v163;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v314.m256i_i64[0] = SecretKeyFactory.getInstance(v314);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v314.m256i_i32[2] = 8;
                                                v170 = new byte[8];
                                                v314.m256i_i64[1] = v170;
                                                if (v170 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v314.m256i_i64[2] = v170;
                                                v314.m256i_i32[6] = 0;
                                                v315 = __PAIR64__((int)(v42 >>> 32), v336);
                                                if ((v314.m256i_i32[6] >= v170.length) || (v314.m256i_i32[6] < 0)) {
                                                    // goto LABEL_313;
                                                }
                                                NativeSupport.setByteArrayRegion(v170, v314.m256i_u32[6], 1, v315);
                                                while (1) {
                                                    v314.m256i_i64[2] = v314.m256i_i64[1];
                                                    v319 = 1;
                                                    v314.m256i_i32[6] = 1;
                                                    v183 = ((long)(v30 << 8)) >> 56;
                                                    v315 = (int)(((int)(v183 >>> 32)) >>> 32);
                                                    v315 = (byte)v183;
                                                    if (v314.m256i_i64[1] == 0) {
                                                        // goto LABEL_325;
                                                    }
                                                    v186 = v314.m256i_i64[1].length;
                                                    if ((v314.m256i_i32[6] >= v186) || (v314.m256i_i32[6] < 0)) {
                                                        // goto LABEL_313;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v315);
                                                    if (v335 >= 0xFF) {
                                                        v401 = *v314.m256i_i8;
                                                        *v314.m256i_i8 = v401;
                                                    } else {
                                                        v187 = v335 + 1;
                                                    }
                                                    v175 = v319 + 1;
                                                    v314.m256i_i32[4] = v319 + 1;
                                                    v314.m256i_i32[6] = 8;
                                                    v174 = 8 + 8;
                                                    v319 = v187;
                                                    if (v174 == 64) {
                                                        v314.m256i_i64[2] = new DESKeySpec();
                                                        if (v314.m256i_i64[2] != 0) {
                                                            *(v314.m256i_u64[2]) = *(v314.m256i_u64[1]);
                                                            v314.m256i_i64[1] = v314.m256i_i64[3];
                                                            v314.m256i_i64[2] = v314.m256i_i64[3];
                                                            v314.m256i_i64[3] = v314.m256i_i64[2];
                                                            if (v314.m256i_i64[2] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            super.<init>(v314.m256i_u64[3]);
                                                            if (v314.m256i_i64[0] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v314.m256i_i64[0] = v314.m256i_i64[0].generateSecret(v314.m256i_u64[1]);
                                                            v197 = new IvParameterSpec();
                                                            v314.m256i_i64[1] = v197;
                                                            if (v197 != 0) {
                                                                v314.m256i_i64[2] = v197;
                                                                v314.m256i_i32[6] = 8;
                                                                v314.m256i_i64[3] = new byte[8];
                                                                if (v314.m256i_i64[3] != 0) {
                                                                    if (v314.m256i_i64[2] == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    super.<init>(v314.m256i_u64[3]);
                                                                    if (v312 == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    v312.init(v313);
                                                                    v312 = 2;
                                                                    v202 = new long[2];
                                                                    if (v202 != 0) {
                                                                        v312 = 0;
                                                                        if (((int)(NativeSupport.raw(24308, v341))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v205 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v341 = v205.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v207 = NewGlobalRef(v341);
                                                                            v204 = sub_46EF4360ED20(env, 24308, v207);
                                                                        }
                                                                        v312 = sub_46EF4360F510(env, v204);
                                                                        v339 = v312;
                                                                        v313 = 0;
                                                                        v314.m256i_i32[0] = 8;
                                                                        while (1) {
                                                                            v337 = 0;
                                                                            v336 = 8;
                                                                            if (self.substring == 0) {
                                                                                break;
                                                                            }
                                                                            if (v204 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v312 = v204.substring(v313);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            if (((int)(NativeSupport.raw(24309, v340))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v219 = NativeSupport.newString(stack);
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v340 = v219.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v221 = NewGlobalRef(v340);
                                                                                v218 = sub_46EF4360ED20(env, 24309, v221);
                                                                            }
                                                                            if (self.getBytes == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (v312 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v312 = v312.getBytes(v218);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v313 = v337;
                                                                            v314.m256i_i64[0] = v312;
                                                                            v314.m256i_i32[2] = 0;
                                                                            if (v312 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if (v314.m256i_i32[2] >= v312.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[2] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v225 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[0] = *(v225 + v314.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v312, v225, 2);
                                                                            v314.m256i_i64[0] = ((long)v314.m256i_u32[0]) << 56;
                                                                            v314.m256i_i64[1] = v312;
                                                                            v314.m256i_i32[4] = 1;
                                                                            if (v314.m256i_i32[4] >= v312.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v227 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[2] = *(v227 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v312, v227, 2);
                                                                            v314.m256i_i64[2] = 2;
                                                                            v314.m256i_i64[0] = ((long)v314.m256i_u8[8]) << 48;
                                                                            v314.m256i_i64[1] = v312;
                                                                            if (v314.m256i_i32[4] >= v312.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v229 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[2] = *(v229 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v312, v229, 2);
                                                                            v314.m256i_i64[2] = 3;
                                                                            v314.m256i_i64[0] = ((long)v314.m256i_u8[8]) << 40;
                                                                            v314.m256i_i64[1] = v312;
                                                                            if (v314.m256i_i32[4] >= v312.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v231 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[2] = *(v231 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v312, v231, 2);
                                                                            v314.m256i_i64[2] = 4;
                                                                            v314.m256i_i64[0] = ((long)v314.m256i_u8[8]) << 32;
                                                                            v314.m256i_i64[1] = v312;
                                                                            if (v314.m256i_i32[4] >= v312.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v233 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[2] = *(v233 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v312, v233, 2);
                                                                            v314.m256i_i64[2] = 5;
                                                                            v314.m256i_i64[0] = (int)(v314.m256i_i32[2] << 24);
                                                                            v314.m256i_i64[1] = v312;
                                                                            if (v314.m256i_i32[4] >= v312.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v235 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[2] = *(v235 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v312, v235, 2);
                                                                            v314.m256i_i64[2] = 6;
                                                                            v314.m256i_i64[0] = v314.m256i_u8[8] << 16;
                                                                            v314.m256i_i64[1] = v312;
                                                                            if (v314.m256i_i32[4] >= v312.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v237 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[2] = *(v237 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v312, v237, 2);
                                                                            v314.m256i_i64[2] = 7;
                                                                            v314.m256i_i64[0] = (int)(v314.m256i_i16[4] << 8);
                                                                            v314.m256i_i64[1] = v312;
                                                                            if ((v314.m256i_i32[4] >= v312.length) || (v314.m256i_i32[4] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v239 = GetPrimitiveArrayCritical(v312, 0);
                                                                            v314.m256i_i32[2] = *(v239 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v312, v239, 2);
                                                                            v314.m256i_i64[0] = v314.m256i_u8[8];
                                                                            v314.m256i_i64[1] = 0xFFFFFFFF;
                                                                            *(v314.m256i_u64[1]) = *v314.m256i_i8;
                                                                            v314.m256i_i64[0] = v314.m256i_i64[2];
                                                                            v314.m256i_i32[2] = 8;
                                                                            v241 = new byte[8];
                                                                            v314.m256i_i64[1] = v241;
                                                                            if (v241 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v314.m256i_i64[2] = v241;
                                                                            v314.m256i_i32[6] = 0;
                                                                            v315 = (int)(SHIBYTE(v314.m256i_u64[1]));
                                                                            if (v314.m256i_i32[6] >= v241.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v241, v314.m256i_u32[6], 1, v315, String.class);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 1;
                                                                            v315 = (int)(SBYTE6(v314.m256i_u64[1]));
                                                                            v245 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v245) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v315);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 2;
                                                                            v315 = (int)(SBYTE5(v314.m256i_u64[1]));
                                                                            v247 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v247) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v315);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 3;
                                                                            v249 = (int)(v314.m256i_u64[1] >>> 32);
                                                                            v249 = SBYTE4(v314.m256i_u64[1]);
                                                                            v250 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v250) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v249);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 4;
                                                                            v252 = v314.m256i_u64[1] >> 24;
                                                                            v252 = SBYTE3(v314.m256i_u64[1]);
                                                                            v253 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v253) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v252);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 5;
                                                                            v255 = v314.m256i_u64[1] >> 16;
                                                                            v255 = SBYTE2(v314.m256i_u64[1]);
                                                                            v256 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v256) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v255);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 6;
                                                                            v258 = v314.m256i_u64[1] >> 8;
                                                                            v258 = SBYTE1(v314.m256i_u64[1]);
                                                                            v259 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v259) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v258);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 7;
                                                                            v315 = (int)(((int)(v314.m256i_u64[1] >>> 32)) >>> 32);
                                                                            v315 = (byte)v314.m256i_u64[1];
                                                                            v261 = v314.m256i_i64[1].length;
                                                                            if ((v314.m256i_i32[6] >= v261) || (v314.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v314.m256i_i64[1], v314.m256i_u32[6], 1, v315);
                                                                            v314.m256i_i64[1] = v312;
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            if (Cipher.class == 0) {
                                                                                break;
                                                                            }
                                                                            if (self.doFinal == 0) {
                                                                                break;
                                                                            }
                                                                            if (v314.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v314.m256i_i64[1] = v314.m256i_i64[1].doFinal(v314.m256i_u64[2]);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            v314.m256i_i32[4] = 0;
                                                                            if (v314.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v265 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[4] >= v265) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v266 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[2] = *(v266 + v314.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v266, 2);
                                                                            v314.m256i_i64[1] = ((long)v314.m256i_u32[2]) << 56;
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v314.m256i_i32[6] = 1;
                                                                            v267 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v267) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v268 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[4] = *(v268 + v314.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v268, 2);
                                                                            v314.m256i_i64[3] = 2;
                                                                            v314.m256i_i64[1] = ((long)v314.m256i_u8[16]) << 48;
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v269 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v269) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v270 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[4] = *(v270 + v314.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v270, 2);
                                                                            v314.m256i_i64[3] = 3;
                                                                            v314.m256i_i64[1] = ((long)v314.m256i_u8[16]) << 40;
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v271 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v271) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v272 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[4] = *(v272 + v314.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v272, 2);
                                                                            v314.m256i_i64[3] = 4;
                                                                            v314.m256i_i64[1] = ((long)v314.m256i_u8[16]) << 32;
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v273 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v273) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v274 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[4] = *(v274 + v314.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v274, 2);
                                                                            v314.m256i_i64[3] = 5;
                                                                            v314.m256i_i64[1] = (int)(v314.m256i_i32[4] << 24);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v275 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v275) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v276 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[4] = *(v276 + v314.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v276, 2);
                                                                            v314.m256i_i64[3] = 6;
                                                                            v314.m256i_i64[1] = v314.m256i_u8[16] << 16;
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v277 = v314.m256i_i64[1].length;
                                                                            if (v314.m256i_i32[6] >= v277) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v314.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v278 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[4] = *(v278 + v314.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v278, 2);
                                                                            v314.m256i_i64[3] = 7;
                                                                            v314.m256i_i64[1] = (int)(v314.m256i_i16[8] << 8);
                                                                            v314.m256i_i64[2] = v314.m256i_i64[1];
                                                                            v279 = v314.m256i_i64[1].length;
                                                                            if ((v314.m256i_i32[6] >= v279) || (v314.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v280 = GetPrimitiveArrayCritical(v314.m256i_i64[1], 0);
                                                                            v314.m256i_i32[4] = *(v280 + v314.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v314.m256i_i64[1], v280, 2);
                                                                            v314.m256i_i64[3] = 255;
                                                                            v314.m256i_i64[1] = v314.m256i_u8[16];
                                                                            *(v314.m256i_u64[1]) = *v314.m256i_i8;
                                                                            v314.m256i_i64[0] = v314.m256i_i64[2];
                                                                            if (v319 < 0xFF) {
                                                                                v288 = v319 + 1;
        }
                                                                            if (v202 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if ((((int)v313) >= v202.length) || (((int)v313) < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            SetLongArrayRegion(v202, (int)v313, 1, v314.m256i_i64[0], Cipher.class);
                                                                            v312 = v336;
                                                                            v313 = v339;
                                                                            if (((int)v336) >= ((int)v339)) {
                                                                                p.g = v202;
                                                                                v305 = new ConcurrentHashMap();
                                                                                if (v305 != 0) {
                                                                                    if (v305 == 0) {
                                                                                        // goto LABEL_325;
                                                                                    }
                                                                                    super.<init>();
                                                                                    p.h = v305;
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (0 == 255) {
                                                                            } else {
                                                                                v209 = 0 + 1;
                                                                            }
                                                                            v313 = v336;
                                                                            v296 = v336 + 8;
                                                                            v314.m256i_i32[0] = v336 + 8;
                                                                            v214 = v337 + 1;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        // goto LABEL_4;
                                                    }
                                                }
                                            }
                                            v313 = v117;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v74 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v312 = v74.charAt(v313);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v312) == 255) {
                                            } else {
                                                v124 = v312 + 1;
                                            }
                                        }
                                        v318 = v124;
                                        v130 = v204 + 1;
                                        v313 = v130;
                                        v131 = (int)(((int)(v313 >>> 32)) >>> 32);
                                        v314.m256i_i32[2] = v312;
                                        v131 = v312 + v130;
                                        v314.m256i_i64[0] = v131;
                                        if (v74 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v312 = v74.substring(v313);
                                        v93 = 0 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_325:
            // label LABEL_326:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
