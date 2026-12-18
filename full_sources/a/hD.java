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

public class hD extends xC {
   private final bE E;
   private final bN U;
   private final AQ O;
   private CEs I;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public hD() {
      long var1 = a ^ 123420737539113L;
      super(eu.B(136, false, zO.c));
      this.E = b<"o">(new bE(this, "Lock Keybind"), b<"d">(-4706747689324308608L, var1), -4706833922047221191L, var1);
      this.U = b<"o">(
         b<"o">(
            b<"o">(
               b<"o">(b<"o">(new bN(this, "Select Range"), 0.1, -4707676087639930608L, var1), 3.0, -4708194192456751750L, var1),
               10.0,
               -4707882596890330151L,
               var1
            ),
            5.0,
            -4707221311990481782L,
            var1
         ),
         b,
         -4706998503291272498L,
         var1
      );
      this.O = (AQ)b<"o">(new AQ(this, "Select Through Walls"), false, -4706636269554976500L, var1);
   }

   @EventHandler
   public native void k(Yh var1);

   public native boolean i(SI var1);

   @Generated
   public native CEs z();

   static {
      Loader.initClass(hD.class);
      _c92e7eccea4e410f277f393d89269caf();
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

   private static native void _c92e7eccea4e410f277f393d89269caf();
}
