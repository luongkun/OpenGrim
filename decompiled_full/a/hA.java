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

public class hA extends xC {
   bE D;
   boolean l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hA() {
      long var1 = a ^ 122490177289456L;
      super(eu.B(a<"x">(3251, 4308991214888290582L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"x">(29461, 6665929002816304828L ^ var1)];
      var10004[0] = a<"x">(13349, 3536185899743850882L ^ var1);
      var10004[1] = a<"x">(26427, 7954245141643453064L ^ var1);
      var10004[2] = a<"x">(13657, 362211257599963379L ^ var1);
      var10004[3] = a<"x">(20824, 8133153458841539834L ^ var1);
      var10004[4] = a<"x">(28264, 500466451584281543L ^ var1);
      var10004[5] = a<"x">(30078, 6257435931379036370L ^ var1);
      var10004[a<"x">(31586, 9115452050983354049L ^ var1)] = a<"x">(13657, 362211257599963379L ^ var1);
      var10004[a<"x">(28234, 6804599342517742591L ^ var1)] = a<"x">(20824, 8133153458841539834L ^ var1);
      var10004[a<"x">(12114, 3132447700541352674L ^ var1)] = a<"x">(4312, 267646823967888752L ^ var1);
      var10004[a<"x">(22489, 7712788997904913010L ^ var1)] = a<"x">(16264, 8800444348178446911L ^ var1);
      var10004[a<"x">(24691, 4990412487241688513L ^ var1)] = a<"x">(28650, 4084737775344544334L ^ var1);
      var10004[a<"x">(32347, 6466901640478161910L ^ var1)] = a<"x">(11473, 2512724562554988919L ^ var1);
      var10004[a<"x">(5526, 3946308735735795766L ^ var1)] = a<"x">(27926, 6862238773510760632L ^ var1);
      var10004[a<"x">(26302, 4928172815904629514L ^ var1)] = a<"x">(30984, 2847907573460368574L ^ var1);
      this.D = b<"å">(
         new bE(this, b<"Ü">(var10004, 8722735544032055563L, var1)),
         b<"Ü">(b<"ø">(8723248811868877906L, var1), 8723839243145670981L, var1),
         8724092694486336171L,
         var1
      );
   }

   @Override
   public native void W();

   @EventHandler
   public native void V(Yr var1);

   @EventHandler
   public native void H(Y5 var1);

   private native void B(Object[] var1);

   private native void Z(Object[] var1);

   private native boolean l(Object[] var1);

   private native boolean d(Object[] var1);

   private native boolean U(Object[] var1);

   private native boolean r(Object[] var1);

   private native boolean D(Object[] var1);

   private native void q(Object[] var1);

   static {
      Loader.initClass(hA.class);
      _edd4338c089bb1cda82363d5dd918b05();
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

   private static native void _edd4338c089bb1cda82363d5dd918b05();
}
