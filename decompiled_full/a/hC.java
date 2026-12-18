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

public class hC extends xC {
   private final AQ w;
   private final AQ G;
   private final bE A;
   private final AC I;
   private final AV R;
   private final aZ p;
   private boolean z;
   private int s;
   private boolean F;
   private zD J;
   private xF D;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hC() {
      long var1 = a ^ 28321451815355L;
      super(eu.B(a<"y">(7263, 4059751272800725446L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"y">(7993, 7132338289807043249L ^ var1)];
      var10004[0] = a<"y">(16231, 6307563888521677564L ^ var1);
      var10004[1] = a<"y">(4279, 8113752842117948722L ^ var1);
      var10004[2] = a<"y">(17711, 2229972750104588451L ^ var1);
      var10004[3] = a<"y">(25302, 8523907388861142877L ^ var1);
      var10004[4] = a<"y">(19135, 2143383940277337898L ^ var1);
      var10004[5] = a<"y">(32186, 8662514366119266356L ^ var1);
      var10004[a<"y">(21189, 8526045774895933277L ^ var1)] = a<"y">(4279, 8113752842117948722L ^ var1);
      var10004[a<"y">(1722, 5774786901264577340L ^ var1)] = a<"y">(27754, 1464969491445537272L ^ var1);
      var10004[a<"y">(32134, 998254484382894081L ^ var1)] = a<"y">(25561, 1448368433785198158L ^ var1);
      this.w = (AQ)b<"Ö">(new AQ(this, b<"µ">(var10004, 4452656654670420251L, var1)), true, 4452481074178037524L, var1);
      var10004 = new int[a<"y">(32134, 998254484382894081L ^ var1)];
      var10004[0] = a<"y">(16231, 6307563888521677564L ^ var1);
      var10004[1] = a<"y">(4279, 8113752842117948722L ^ var1);
      var10004[2] = a<"y">(17711, 2229972750104588451L ^ var1);
      var10004[3] = a<"y">(25302, 8523907388861142877L ^ var1);
      var10004[4] = a<"y">(19135, 2143383940277337898L ^ var1);
      var10004[5] = a<"y">(16231, 6307563888521677564L ^ var1);
      var10004[a<"y">(21189, 8526045774895933277L ^ var1)] = a<"y">(28372, 5165179070405827396L ^ var1);
      var10004[a<"y">(1722, 5774786901264577340L ^ var1)] = a<"y">(27754, 1464969491445537272L ^ var1);
      this.G = (AQ)b<"Ö">(new AQ(this, b<"µ">(var10004, 4452656654670420251L, var1)), true, 4452481074178037524L, var1);
      var10004 = new int[a<"y">(31244, 2546688884749619103L ^ var1)];
      var10004[0] = a<"y">(16231, 6307563888521677564L ^ var1);
      var10004[1] = a<"y">(25024, 4623147662643680340L ^ var1);
      var10004[2] = a<"y">(17711, 2229972750104588451L ^ var1);
      var10004[3] = a<"y">(28372, 5165179070405827396L ^ var1);
      var10004[4] = a<"y">(24016, 4907980763402037318L ^ var1);
      var10004[5] = a<"y">(27615, 2816784706590072384L ^ var1);
      var10004[a<"y">(21189, 8526045774895933277L ^ var1)] = a<"y">(17711, 2229972750104588451L ^ var1);
      var10004[a<"y">(1722, 5774786901264577340L ^ var1)] = a<"y">(28372, 5165179070405827396L ^ var1);
      var10004[a<"y">(32134, 998254484382894081L ^ var1)] = a<"y">(25302, 8523907388861142877L ^ var1);
      var10004[a<"y">(7993, 7132338289807043249L ^ var1)] = a<"y">(2634, 1810684414468833238L ^ var1);
      var10004[a<"y">(9502, 6057300398017843331L ^ var1)] = a<"y">(19135, 2143383940277337898L ^ var1);
      var10004[a<"y">(18012, 7340478355708310477L ^ var1)] = a<"y">(16164, 931858633308441261L ^ var1);
      var10004[a<"y">(14773, 2519650635862019128L ^ var1)] = a<"y">(23803, 1927667517170772351L ^ var1);
      var10004[a<"y">(19655, 8003887755143510365L ^ var1)] = a<"y">(4931, 6851025651930932937L ^ var1);
      this.A = b<"Ö">(new bE(this, b<"µ">(var10004, 4452656654670420251L, var1)), b<"w">(4455641795873119378L, var1), 4452760419448488092L, var1);
      this.I = new AC(this, false, true);
      this.R = new AV(this);
      this.p = b<"µ">(4455394016908231832L, var1);
      b<"Ö">(this.R, this.G::f, 4453772066964961787L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void Y(Yh var1);

   @EventHandler
   public native void G(Y4 var1);

   @EventHandler
   public native void H(YV var1);

   @EventHandler
   public native void a(Yr var1);

   @EventHandler
   public native void e(Ya var1);

   private native boolean B(Object[] var1);

   private native int a(Object[] var1);

   private static native TU l(Object[] var0);

   private native boolean U(Object[] var1);

   private native boolean y(Object[] var1);

   private native void L(Object[] var1);

   private native void a(Object[] var1);

   static {
      Loader.initClass(hC.class);
      _3a04b6b607fd6ba3e1e3d514b62c0731();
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

   private static native void _3a04b6b607fd6ba3e1e3d514b62c0731();
}
