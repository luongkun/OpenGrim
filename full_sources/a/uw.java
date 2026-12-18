package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class uw extends xC {
   private final bN J;
   private final bZ N;
   private final ri p;
   private final ri Z;
   private final ri I;
   private final bN S;
   private final bE G;
   private final AQ h;
   private final AQ l;
   private final bN a;
   private final aZ q;
   private boolean r;
   private static long b;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap j;
   private static Map k;
   private static Object[] n;
   private static String[] o;

   public uw() {
      long var1 = b ^ 54978287631550L;
      super(eu.B(59, false, zO.z));
      this.J = c<"Ê">(
         c<"Ê">(
            c<"Ê">(
               c<"Ê">(c<"Ê">(new bN(this, "Follow Distance"), 1.0, -7430161127247633493L, var1), 0.0, -7429971287086327161L, var1),
               100.0,
               -7430464922681639419L,
               var1
            ),
            10.0,
            -7428792547770789314L,
            var1
         ),
         " blocks",
         -7429296519560594030L,
         var1
      );
      this.N = new bZ(this, "Firework Use Mode");
      this.p = new ri(
         this.N,
         c<"ß">(
            new int[]{
               78,
               111,
               110,
               101
            },
            -7429129976680997083L,
            var1
         )
      );
      bZ var10003 = this.N;
      this.Z = new ri(var10003, "On Bind");
      this.I = c<"Ê">(
         new ri(
            this.N,
            c<"ß">(
               new int[]{
                  65,
                  117,
                  116,
                  111
               },
               -7429129976680997083L,
               var1
            )
         ),
         -7428835820060482222L,
         var1
      );
      this.S = c<"Ê">(
         c<"Ê">(
            c<"Ê">(
               c<"Ê">(c<"Ê">(new bN(this, "Firework Cooldown"), 1.0, -7430161127247633493L, var1), 0.0, -7429971287086327161L, var1),
               60.0,
               -7430464922681639419L,
               var1
            ),
            2.0,
            -7428792547770789314L,
            var1
         ),
         " ticks",
         -7429296519560594030L,
         var1
      );
      this.G = c<"Ê">(new bE(this, "Firework Key"), c<"h">(-7429454241544814167L, var1), -7429244109455414988L, var1);
      this.h = (AQ)c<"Ê">(new AQ(this, "Elytra Bounce"), false, -7429509048694901572L, var1);
      this.l = (AQ)c<"Ê">(new AQ(this, "Overshoot"), false, -7429509048694901572L, var1);
      this.a = c<"Ê">(
         c<"Ê">(
            c<"Ê">(
               c<"Ê">(c<"Ê">(new bN(this, "Overshoot Value"), 0.01, -7430161127247633493L, var1), 0.0, -7429971287086327161L, var1),
               5.0,
               -7430464922681639419L,
               var1
            ),
            3.0,
            -7428792547770789314L,
            var1
         ),
         " ticks",
         -7429296519560594030L,
         var1
      );
      this.q = c<"ß">(-7429562627333769076L, var1);
      c<"Ê">(this.G, this.Z::P, -7430087577517487382L, var1);
      c<"Ê">(this.S, this.I::P, -7427671339600242360L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void j(Y5 var1);

   @EventHandler
   public native void b(Yh var1);

   public native boolean A(zr var1);

   @Generated
   public native bN t();

   @Generated
   public native bZ U();

   @Generated
   public native ri X();

   @Generated
   public native ri M();

   @Generated
   public native ri b();

   @Generated
   public native bN Z();

   @Generated
   public native bE w();

   @Generated
   public native AQ F();

   @Generated
   public native AQ E();

   @Generated
   public native bN B();

   @Generated
   public native aZ S();

   @Generated
   public native boolean V();

   static {
      Loader.initClass(uw.class);
      _4a1c0497fd65177ca529c067929731c0();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _4a1c0497fd65177ca529c067929731c0();
}
