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

public class ue extends xC {
   private final AQ G;
   private final AQ U;
   private final AQ k;
   private final bA g;
   private final bJ u;
   private final AQ w;
   private final AQ d;
   private final b0 q;
   private boolean v;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap f;
   private static Map h;
   private static Object[] j;
   private static String[] l;

   public ue() {
      long var1 = a ^ 103213484294178L;
      super(eu.B(62, false, zO.z));
      this.G = (AQ)b<"l">(new AQ(this, "Blocks"), true, 7169698299124748589L, var1);
      this.U = (AQ)b<"l">(
         new AQ(
            this,
            b<"Ï">(
               new int[]{
                  73,
                  116,
                  101,
                  109,
                  115
               },
               7168823648124703834L,
               var1
            )
         ),
         false,
         7169698299124748589L,
         var1
      );
      this.k = (AQ)b<"l">(new AQ(this, "Only For Valid Blocks"), false, 7169698299124748589L, var1);
      this.g = b<"l">(new bA(this, "Valid Blocks"), CFi.Z, 7168910546265094980L, var1);
      this.u = b<"l">(
         b<"l">(
            b<"l">(
               b<"l">(b<"l">(new bJ(this, "Right Click Delay"), 1.0, 7165691400396902056L, var1), 0.0, 7168413529487090347L, var1),
               4.0,
               7168491338468164596L,
               var1
            ),
            0.0,
            0.0,
            7169325806074824998L,
            var1
         ),
         b,
         7169041744641126912L,
         var1
      );
      this.w = (AQ)b<"l">(new AQ(this, "Only If You Can Place"), false, 7169698299124748589L, var1);
      this.d = (AQ)b<"l">(new AQ(this, "Only For Slots"), false, 7169698299124748589L, var1);
      this.q = new b0(
         this,
         b<"Ï">(
            new int[]{
               83,
               108,
               111,
               116,
               115
            },
            7168823648124703834L,
            var1
         )
      );
      b<"l">(this.g, this.k::f, 7169611201992952844L, var1);
      b<"l">(this.q, this.d::f, 7168079585885897646L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void i(Yy var1);

   @EventHandler
   public native void B(Y8 var1);

   private native boolean a(Object[] var1);

   @EventHandler
   public native void u(Y5 var1);

   static {
      Loader.initClass(ue.class);
      _b64bb147ce0618449d6b05ccc76a35da();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _b64bb147ce0618449d6b05ccc76a35da();
}
