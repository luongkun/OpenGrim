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
import native.Loader;

public abstract class h5 extends hw {
   private final bu D;
   private final rR j;
   private final rR k;
   private final rR Yy;
   private final bE S;
   private final bN E;
   private boolean YS;
   private static long ab;
   private static long[] mb;
   private static ConcurrentMap nb;
   private static Map ob;
   private static Object[] yb;
   private static String[] zb;

   protected h5(eu var1, boolean var2) {
      long var3 = ab ^ 131519342556453L;
      super(var1, var2);
      this.D = h<"Ù">(new bu(this, "Activate On"), 1, 2400295853938009272L, var3);
      bu var10003 = this.D;
      this.j = h<"Ù">(new rR(var10003, "Always"), 2398842277156699901L, var3);
      this.k = new rR(
         this.D,
         h<"t">(
            new int[]{75, 101, 121},
            2399720544705710514L,
            var3
         )
      );
      var10003 = this.D;
      this.Yy = new rR(var10003, "Health Threshold");
      this.S = new bE(this, "Activation Key");
      this.E = h<"Ù">(
         h<"Ù">(
            h<"Ù">(
               h<"Ù">(h<"Ù">(new bN(this, "Minimal Health %"), 1.0, 2398239603775924523L, var3), 0.0, 2398465895316052208L, var3),
               100.0,
               2400349177190702073L,
               var3
            ),
            50.0,
            2399912712604978839L,
            var3
         ),
         "%",
         2399642922105475970L,
         var3
      );
      h<"Ù">(this.D, 0, 2399683086157578083L, var3);
      h<"Ù">(this.S, this.k::P, 2398628371901613811L, var3);
      h<"Ù">(this.E, this.Yy::P, 2399296855049928314L, var3);
   }

   @Override
   public native void W();

   @EventHandler
   public final native void y(Yh var1);

   protected final native boolean Q();

   protected final native void i();

   protected final native void j(IR var1);

   protected final native void M();

   protected final native void g();

   private native void y(Object[] var1);

   static {
      Loader.initClass(h5.class);
      _9234cb7fcf4ced0ccbe2a357ad2ec05b();
   }

   private static native Pl a(Pl var0);

   private static native int c(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native int m(long var0, long var2);

   private static native void d();

   private static native Class n(long var0, long var2);

   private static native Field g(Class var0, String var1, Class var2);

   private static native Field h(Class var0, String var1, Class var2);

   private static native Field o(long var0, long var2);

   private static native Method g(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method p(long var0, long var2);

   private static native MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite h(Lookup var0, String var1, MethodType var2);

   private static native void _9234cb7fcf4ced0ccbe2a357ad2ec05b();
}
