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

public class u2 extends xC {
   private final AQ E;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public u2() {
      long var1 = a ^ 77944637530685L;
      super(eu.B(a<"a">(23438, 7275256976857115700L ^ var1), false, zO.P));
      int[] var10004 = new int[a<"a">(31231, 459886509781323328L ^ var1)];
      var10004[0] = a<"a">(4437, 6652372921074312939L ^ var1);
      var10004[1] = a<"a">(28061, 5601520857350543922L ^ var1);
      var10004[2] = a<"a">(21101, 8104120105162319303L ^ var1);
      var10004[3] = a<"a">(28061, 5601520857350543922L ^ var1);
      var10004[4] = a<"a">(19321, 49467955570851023L ^ var1);
      var10004[5] = a<"a">(8904, 6654338400960992619L ^ var1);
      var10004[a<"a">(13293, 2628812327852033091L ^ var1)] = a<"a">(28061, 5601520857350543922L ^ var1);
      var10004[a<"a">(13281, 2874704860133999684L ^ var1)] = a<"a">(878, 455684310062167234L ^ var1);
      var10004[a<"a">(26962, 4582300235817328368L ^ var1)] = a<"a">(27520, 6447175446208257084L ^ var1);
      var10004[a<"a">(25573, 686747826697606209L ^ var1)] = a<"a">(30710, 8326552891678916701L ^ var1);
      var10004[a<"a">(6792, 6286726603317407023L ^ var1)] = a<"a">(878, 455684310062167234L ^ var1);
      var10004[a<"a">(21439, 8191319932610585602L ^ var1)] = a<"a">(4791, 1033059415319143683L ^ var1);
      var10004[a<"a">(12614, 3114755922369365739L ^ var1)] = a<"a">(30535, 7559742505141108988L ^ var1);
      var10004[a<"a">(1938, 1425553255526854693L ^ var1)] = a<"a">(18559, 6000632384180338631L ^ var1);
      var10004[a<"a">(13371, 6303893706318201754L ^ var1)] = a<"a">(6388, 5345621341729386332L ^ var1);
      var10004[a<"a">(22621, 5657225801651826660L ^ var1)] = a<"a">(19321, 49467955570851023L ^ var1);
      var10004[a<"a">(23346, 6063147564842790043L ^ var1)] = a<"a">(18559, 6000632384180338631L ^ var1);
      var10004[a<"a">(19406, 3470093251184475246L ^ var1)] = a<"a">(23189, 3132686838382308659L ^ var1);
      this.E = (AQ)b<"b">(new AQ(this, b<"s">(var10004, -2370351362270528743L, var1)), false, -2369571760364431189L, var1);
   }

   @EventHandler
   public native void t(Jd var1);

   @Generated
   public native AQ W();

   static {
      Loader.initClass(u2.class);
      _1b60e2248c318375c6adacbaf7061ff6();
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

   private static native void _1b60e2248c318375c6adacbaf7061ff6();
}
