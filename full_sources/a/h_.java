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

public class h_ extends xC {
   private final AQ n;
   private final bZ f;
   private final ri X;
   private final ri J;
   private final bc V;
   private final AC S;
   private boolean o;
   private CEs z;
   private zD N;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] g;
   private static String[] h;

   public h_() {
      long var1 = a ^ 99052887203404L;
      super(eu.B(150, false, zO.c));
      this.n = new AQ(this, "Change Armor");
      this.f = new bZ(this, "Armor Change Timing");
      bZ var10003 = this.f;
      this.X = new ri(var10003, "After Spear Hit");
      var10003 = this.f;
      this.J = new ri(var10003, "Before Mace Hit");
      int var10000 = b<"ú">(1388956367479954630L, var1);
      this.V = new bc(this);
      int var3 = var10000;

      try {
         this.S = new AC(this, false, true);
         b<"â">(this.f, this.n::f, 1387388949808094853L, var1);
         if (b<"ú">(1388911221696241005L, var1)) {
            b<"ú">(++var3, 1387190584389702944L, var1);
         }
      } catch (Pl var4) {
         throw b<"ú">(var4, 1388523765496268014L, var1);
      }
   }

   @Override
   public native void W();

   @EventHandler
   public native void c(Yr var1);

   @EventHandler
   public native void F(Yo var1);

   @EventHandler
   public native void Y(Y5 var1);

   private native void d(Object[] var1);

   private native boolean B(Object[] var1);

   private native void l(Object[] var1);

   private native void S(Object[] var1);

   private native void I(Object[] var1);

   @Generated
   public native AQ S();

   @Generated
   public native bZ n();

   @Generated
   public native ri O();

   @Generated
   public native ri S();

   @Generated
   public native bc j();

   @Generated
   public native AC n();

   @Generated
   public native boolean m();

   @Generated
   public native CEs S();

   @Generated
   public native zD z();

   static {
      Loader.initClass(h_.class);
      _6eda3fe45809edf5634796bf820aed57();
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

   private static native void _6eda3fe45809edf5634796bf820aed57();
}
