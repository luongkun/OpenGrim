package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class uJ extends xC {
   private final rJ G;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public uJ() {
      long var1 = a ^ 53772887545398L;
      super(eu.B((int)b, false, zO.P));
      this.G = new rJ();
   }

   @EventHandler(priority = Priority.CRITICAL)
   public native void t(YV var1);

   @EventHandler(priority = Priority.LOW)
   public native void F(YN var1);

   @EventHandler
   public native void q(Y5 var1);

   @EventHandler
   public native void C(Ya var1);

   @EventHandler
   public native void p(Yr var1);

   @Override
   public native void W();

   static {
      Loader.initClass(uJ.class);
      _b65a4ee87155ba6dc5523cc22e102bd6();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _b65a4ee87155ba6dc5523cc22e102bd6();
}
