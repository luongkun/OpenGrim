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

public class hd extends xC {
   private final AV k;
   private final bN G;
   private boolean n;
   private boolean v;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hd() {
      long var1 = a ^ 107472264740305L;
      super(eu.B(46, false, zO.P));
      this.k = new AV(this);
      this.G = b<"Î">(
         b<"Î">(
            b<"Î">(b<"Î">(new bN(this, "Target Pitch"), 1.0, 1654677933563844999L, var1), 0.0, 1652852839972179943L, var1),
            90.0,
            1655064114117680937L,
            var1
         ),
         75.0,
         1654441509599179213L,
         var1
      );
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler(priority = Priority.LOWEST)
   public native void L(YV var1);

   @EventHandler
   public native void b(Y4 var1);

   @EventHandler
   public native void U(Y5 var1);

   @EventHandler
   public native void y(Yr var1);

   @EventHandler
   public native void E(Yo var1);

   static native boolean j(Object[] var0);

   private native M3 y(Object[] var1);

   private native void I(Object[] var1);

   static {
      Loader.initClass(hd.class);
      _fbcd4f210af31cea0a07322c978992bc();
   }

   private static native Pl a(Pl var0);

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

   private static native void _fbcd4f210af31cea0a07322c978992bc();
}
