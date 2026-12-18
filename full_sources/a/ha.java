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
import org.jspecify.annotations.Nullable;

public class ha extends xC {
   private final bZ M;
   private final ri c;
   private final ri o;
   private final AQ b;
   private final bN X;
   private final bJ n;
   private final AC l;
   private final bN I;
   private final dp a;
   private boolean F;
   private int R;
   private int E;
   private int G;
   private long J;
   private boolean v;
   private boolean u;
   private int A;
   private zD w;
   private static long d;
   private static String[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static long[] j;
   private static ConcurrentMap k;
   private static Map p;
   private static long q;
   private static Object[] r;
   private static String[] s;

   public ha() {
      long var1 = d ^ 126887451985361L;
      super(eu.B(117, false, zO.c));
      this.M = new bZ(this, "Trigger");
      this.c = new ri(
         this.M,
         c<"á">(
            new int[]{
               65,
               117,
               116,
               111
            },
            -7899446392199243857L,
            var1
         )
      );
      bZ var10003 = this.M;
      this.o = new ri(var10003, "On Attack");
      this.b = (AQ)c<"S">(new AQ(this, "Change Armor"), false, -7906479180968075200L, var1);
      this.X = c<"S">(
         c<"S">(
            c<"S">(
               c<"S">(c<"S">(new bN(this, "Min Fall Distance"), 0.1, -7907291699430974714L, var1), 0.0, -7908320098615717170L, var1),
               12.0,
               -7907617094698784011L,
               var1
            ),
            1.5,
            -7907133308961867324L,
            var1
         ),
         " blocks",
         -7906244325960216389L,
         var1
      );
      this.n = c<"S">(
         c<"S">(
            c<"S">(
               c<"S">(c<"S">(new bJ(this, "Mace Delay"), 1.0, -7908035243590505852L, var1), 1.0, -7907034505282240214L, var1),
               4.0,
               -7907454857832510208L,
               var1
            ),
            1.0,
            1.0,
            -7906527662467759033L,
            var1
         ),
         " ticks",
         -7906139023875471015L,
         var1
      );
      this.l = new AC(this, false, false);
      this.I = c<"S">(
         c<"S">(
            c<"S">(
               c<"S">(c<"S">(new bN(this, "Chance"), 1.0, -7907291699430974714L, var1), 1.0, -7908320098615717170L, var1),
               100.0,
               -7907617094698784011L,
               var1
            ),
            100.0,
            -7907133308961867324L,
            var1
         ),
         "%",
         -7906244325960216389L,
         var1
      );
      this.a = new dp();
      this.E = -1;
      this.G = -1;
      this.A = -1;
   }

   @Override
   public native void W();

   @EventHandler
   public native void E(Yr var1);

   @EventHandler
   public native void O(YF var1);

   @EventHandler
   public native void n(Y4 var1);

   @EventHandler
   public native void M(Y5 var1);

   private native CEs u(Object[] var1);

   private native @Nullable CEs C(Object[] var1);

   private native boolean Z(Object[] var1);

   private native @Nullable C01 w(Object[] var1);

   private native boolean s(Object[] var1);

   private native void B(Object[] var1);

   private native void a(Object[] var1);

   private native void u(Object[] var1);

   private native void w(Object[] var1);

   private native boolean W(Object[] var1);

   private native boolean B(Object[] var1);

   private native void M(Object[] var1);

   private native boolean P(Object[] var1);

   private native void c(Object[] var1);

   private native boolean d(Object[] var1);

   private native boolean n(Object[] var1);

   private native boolean X(Object[] var1);

   @Generated
   public native bZ B();

   @Generated
   public native ri q();

   @Generated
   public native ri h();

   @Generated
   public native AQ j();

   @Generated
   public native bN S();

   @Generated
   public native bJ m();

   @Generated
   public native AC O();

   @Generated
   public native bN I();

   @Generated
   public native dp c();

   @Generated
   public native boolean p();

   @Generated
   public native int V();

   @Generated
   public native int w();

   @Generated
   public native int m();

   @Generated
   public native long q();

   @Generated
   public native boolean T();

   @Generated
   public native boolean m();

   @Generated
   public native int h();

   @Generated
   public native zD i();

   static {
      Loader.initClass(ha.class);
      _fb6228bf98b77853bcc9e18015c6789c();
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

   private static native void _fb6228bf98b77853bcc9e18015c6789c();
}
